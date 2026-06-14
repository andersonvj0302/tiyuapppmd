package com.tiyu.app.ui.history

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.tiyu.app.TiyuApplication
import com.tiyu.app.databinding.FragmentHistoryBinding
import com.tiyu.app.ui.common.ViewModelFactory
import com.tiyu.app.ui.home.RecentActivityAdapter

class HistoryFragment : Fragment() {
    private var _binding: FragmentHistoryBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HistoryViewModel by viewModels {
        val container = (requireActivity().application as TiyuApplication).appContainer
        ViewModelFactory { HistoryViewModel(container.authRepository, container.trainingRepository) }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHistoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val adapter = RecentActivityAdapter()
        binding.recyclerHistory.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerHistory.adapter = adapter
        binding.toolbar.setNavigationOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }
        viewModel.history.observe(viewLifecycleOwner) { sessions ->
            adapter.submitList(sessions)
            val isEmpty = sessions.isEmpty()
            binding.tvHistoryEmpty.visibility = if (isEmpty) View.VISIBLE else View.GONE
            binding.recyclerHistory.visibility = if (isEmpty) View.GONE else View.VISIBLE
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.refresh()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
