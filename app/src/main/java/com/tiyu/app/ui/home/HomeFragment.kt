package com.tiyu.app.ui.home

import android.content.pm.PackageManager
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.tiyu.app.R
import com.tiyu.app.TiyuApplication
import com.tiyu.app.databinding.FragmentHomeBinding
import com.tiyu.app.domain.model.TrainingSession
import com.tiyu.app.services.voice.VoiceCommandManager
import com.tiyu.app.services.voice.VoiceControlForegroundService
import com.tiyu.app.services.voice.VoiceEvent
import com.tiyu.app.services.voice.VoiceEventBus
import com.tiyu.app.ui.common.PermissionHelper
import com.tiyu.app.ui.common.ViewModelFactory
import com.tiyu.app.work.ReportWorkScheduler
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private var wasTrackingActive = false

    private val viewModel: HomeViewModel by viewModels {
        val container = (requireActivity().application as TiyuApplication).appContainer
        ViewModelFactory {
            HomeViewModel(
                container.authRepository,
                container.trainingRepository,
                container.activityTrackingManager
            )
        }
    }

    private val permissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { results ->
        val granted = results.values.all { it }
        if (granted) {
            startVoiceListening()
        } else {
            Toast.makeText(requireContext(), getString(R.string.permissions_required), Toast.LENGTH_LONG).show()
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val adapter = RecentActivityAdapter()
        binding.recyclerRecent.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerRecent.isNestedScrollingEnabled = false
        binding.recyclerRecent.adapter = adapter

        Glide.with(this)
            .load(R.drawable.img_runner_bg)
            .circleCrop()
            .into(binding.ivProfile)

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                VoiceEventBus.events.collect { event ->
                    when (event) {
                        is VoiceEvent.Status -> {
                            if (viewModel.trackingState.value?.isActive != true) {
                                binding.tvTrackingStatus.text = event.message
                            }
                        }
                        is VoiceEvent.Command -> {
                            if (event.command == VoiceCommandManager.VoiceCommand.START &&
                                viewModel.trackingState.value?.isActive != true &&
                                !viewModel.startTracking()
                            ) {
                                Toast.makeText(
                                    requireContext(),
                                    getString(R.string.tracking_start_failed),
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                    }
                }
            }
        }

        binding.btnHistory.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_historyFragment)
        }
        binding.btnHistory.setOnLongClickListener {
            ReportWorkScheduler.enqueueTestReport(requireContext().applicationContext)
            Toast.makeText(requireContext(), getString(R.string.report_test_triggered), Toast.LENGTH_SHORT).show()
            true
        }
        binding.btnLogout.setOnClickListener {
            stopVoiceListening()
            viewModel.stopTrackingIfActive()
            viewModel.logout()
            findNavController().navigate(R.id.action_homeFragment_to_welcomeFragment)
        }
        binding.btnPlayContainer.setOnClickListener { handleTrackingToggle() }
        binding.btnPlayInner.setOnClickListener { handleTrackingToggle() }

        viewModel.currentUser.observe(viewLifecycleOwner) { user ->
            binding.tvWelcome.text = getString(R.string.demo_profile_name, user.username)
            ensurePermissionsAndVoice(user.id)
        }
        viewModel.latestMetric.observe(viewLifecycleOwner) { metric ->
            val tracking = viewModel.trackingState.value
            if (tracking?.isActive != true) {
                bindCharts(
                    distanceKm = metric?.distanceKm ?: 0.0,
                    pushUps = metric?.pushUps ?: 0,
                    history = viewModel.recentHistory.value.orEmpty()
                )
            }
        }
        viewModel.metrics.observe(viewLifecycleOwner) { items ->
            if (viewModel.trackingState.value?.isActive != true) {
                bindStoredMetrics(items)
            }
        }
        viewModel.trackingState.observe(viewLifecycleOwner) { tracking ->
            updateTrackingUi(tracking)
            bindCharts(
                distanceKm = tracking.distanceKm,
                pushUps = tracking.pushUps,
                history = viewModel.recentHistory.value.orEmpty()
            )

            if (tracking.isActive && !wasTrackingActive) {
                Toast.makeText(requireContext(), getString(R.string.tracking_started), Toast.LENGTH_SHORT).show()
            } else if (!tracking.isActive && wasTrackingActive) {
                Toast.makeText(requireContext(), getString(R.string.tracking_stopped), Toast.LENGTH_SHORT).show()
            }
            wasTrackingActive = tracking.isActive
        }
        viewModel.recentHistory.observe(viewLifecycleOwner) { sessions ->
            adapter.submitList(sessions)
            binding.tvRecentEmpty.visibility = if (sessions.isEmpty()) View.VISIBLE else View.GONE
            binding.recyclerRecent.visibility = if (sessions.isEmpty()) View.GONE else View.VISIBLE
            val tracking = viewModel.trackingState.value
            val metric = viewModel.latestMetric.value
            bindCharts(
                distanceKm = tracking?.distanceKm ?: metric?.distanceKm ?: 0.0,
                pushUps = tracking?.pushUps ?: metric?.pushUps ?: 0,
                history = sessions
            )
        }
        viewModel.syncMessage.observe(viewLifecycleOwner) { message ->
            if (!message.isNullOrBlank()) {
                binding.metricSummary.text = message
                Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
            }
        }

        viewModel.refresh()
    }

    override fun onStart() {
        super.onStart()
        ensurePermissionsAndVoice(viewModel.resolveUserId())
    }

    override fun onResume() {
        super.onResume()
        viewModel.refresh()
    }

    override fun onStop() {
        stopVoiceListening()
        super.onStop()
    }

    override fun onDestroyView() {
        stopVoiceListening()
        super.onDestroyView()
        _binding = null
    }

    private fun handleTrackingToggle() {
        if (viewModel.resolveUserId() <= 0L) {
            Toast.makeText(requireContext(), getString(R.string.user_not_ready), Toast.LENGTH_SHORT).show()
            viewModel.refresh()
            return
        }

        val started = viewModel.toggleTracking()
        if (!started && viewModel.trackingState.value?.isActive != true) {
            Toast.makeText(requireContext(), getString(R.string.tracking_start_failed), Toast.LENGTH_SHORT).show()
        }
    }

    private fun updateTrackingUi(tracking: com.tiyu.app.domain.model.TrackingState) {
        if (tracking.isActive) {
            binding.tvTrackingStatus.text = getString(R.string.tracking_active)
            binding.tvPlayLabel.text = "STOP"
            binding.tvPlayAction.text = getString(R.string.start_control)
            binding.metricDistanceSubtitle.text = getString(R.string.tracking_speed, tracking.speedKmh)
            binding.metricPushupsSubtitle.text = getString(R.string.tracking_motion, tracking.motionIntensity)
            binding.metricSummary.text = getString(R.string.tracking_elapsed_seconds, tracking.elapsedSeconds)
        } else {
            binding.tvTrackingStatus.text = getString(R.string.voice_commands_hint)
            binding.tvPlayLabel.text = "PLAY"
            binding.tvPlayAction.text = getString(R.string.start_control)
            viewModel.metrics.value?.let { bindStoredMetrics(it) }
        }
    }

    private fun bindCharts(distanceKm: Double, pushUps: Int, history: List<TrainingSession>) {
        DashboardChartBinder.bindDistancePieChart(binding.chartDistance, distanceKm)
        val recentReps = history
            .filter { it.repetitions > 0 }
            .take(5)
            .map { it.repetitions }
            .reversed()
        DashboardChartBinder.bindPushUpsBarChart(binding.chartPushups, pushUps, recentReps)
    }

    private fun bindStoredMetrics(items: List<com.tiyu.app.domain.model.DashboardMetric>) {
        binding.metricDistanceTitle.text = items.getOrNull(0)?.title.orEmpty()
        binding.metricDistanceSubtitle.text = items.getOrNull(0)?.subtitle.orEmpty()
        binding.metricPushupsTitle.text = items.getOrNull(1)?.title.orEmpty()
        binding.metricPushupsSubtitle.text = items.getOrNull(1)?.subtitle.orEmpty()
        if (viewModel.trackingState.value?.isActive != true) {
            binding.metricSummary.text = items.getOrNull(2)?.let { "${it.title}: ${it.value}" }.orEmpty()
        }
    }

    private fun ensurePermissionsAndVoice(userId: Long) {
        if (userId <= 0L) return
        val missing = PermissionHelper.trackingPermissions.any {
            ContextCompat.checkSelfPermission(requireContext(), it) != PackageManager.PERMISSION_GRANTED
        }
        if (missing) {
            permissionLauncher.launch(PermissionHelper.trackingPermissions)
        } else {
            startVoiceListening()
        }
    }

    private fun startVoiceListening() {
        val userId = viewModel.resolveUserId()
        if (userId <= 0L) return
        VoiceControlForegroundService.start(requireContext().applicationContext, userId)
    }

    private fun stopVoiceListening() {
        VoiceControlForegroundService.stop(requireContext().applicationContext)
    }
}
