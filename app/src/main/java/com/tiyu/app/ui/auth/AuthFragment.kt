package com.tiyu.app.ui.auth

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.tiyu.app.R
import com.tiyu.app.TiyuApplication
import com.tiyu.app.databinding.FragmentAuthBinding
import com.tiyu.app.domain.model.AuthMode
import com.tiyu.app.ui.common.ViewModelFactory

class AuthFragment : Fragment() {
    private var _binding: FragmentAuthBinding? = null
    private val binding get() = _binding!!

    private val viewModel: AuthViewModel by viewModels {
        val container = (requireActivity().application as TiyuApplication).appContainer
        ViewModelFactory {
            AuthViewModel(
                container.authRepository,
                container.trainingRepository,
                requireActivity().application
            )
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAuthBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val mode = when (arguments?.getString(ARG_MODE)) {
            AuthMode.REGISTER.name -> AuthMode.REGISTER
            else -> AuthMode.LOGIN
        }
        configureMode(mode)

        binding.btnAction.setOnClickListener {
            viewModel.submit(
                mode = mode,
                username = binding.etUsername.text?.toString().orEmpty(),
                password = binding.etPassword.text?.toString().orEmpty(),
                confirmPassword = binding.etConfirmPassword.text?.toString(),
                email = binding.etEmail.text?.toString().orEmpty()
            )
        }

        viewModel.authState.observe(viewLifecycleOwner) { result ->
            Toast.makeText(requireContext(), result.message, Toast.LENGTH_SHORT).show()
            if (result.success) {
                findNavController().navigate(R.id.action_authFragment_to_biometricFragment)
            }
        }
    }

    private fun configureMode(mode: AuthMode) {
        val isRegister = mode == AuthMode.REGISTER
        binding.tvTitle.text = if (isRegister) getString(R.string.register) else getString(R.string.login)
        binding.btnAction.text = if (isRegister) getString(R.string.register) else getString(R.string.login)
        binding.confirmPasswordLayout.visibility = if (isRegister) View.VISIBLE else View.GONE
        binding.emailLayout.visibility = if (isRegister) View.VISIBLE else View.GONE
        binding.tvAuthHint.text = if (isRegister) {
            getString(R.string.register_email_hint)
        } else {
            getString(R.string.auth_hint)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val ARG_MODE = "mode"
    }
}
