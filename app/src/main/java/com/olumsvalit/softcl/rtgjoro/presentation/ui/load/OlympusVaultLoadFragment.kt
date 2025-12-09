package com.olumsvalit.softcl.rtgjoro.presentation.ui.load

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.olumsvalit.softcl.MainActivity
import com.olumsvalit.softcl.R
import com.olumsvalit.softcl.databinding.FragmentLoadOlympusVaultBinding
import com.olumsvalit.softcl.rtgjoro.data.shar.OlympusVaultSharedPreference
import kotlinx.coroutines.launch
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.viewModel


class OlympusVaultLoadFragment : Fragment(R.layout.fragment_load_olympus_vault) {
    private lateinit var olympusVaultLoadBinding: FragmentLoadOlympusVaultBinding

    private val olympusVaultLoadViewModel by viewModel<OlympusVaultLoadViewModel>()

    private val olympusVaultSharedPreference by inject<OlympusVaultSharedPreference>()

    private var olympusVaultUrl = ""

    private val olympusVaultRequestNotificationPermission = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            olympusVaultNavigateToSuccess(olympusVaultUrl)
        } else {
            if (shouldShowRequestPermissionRationale(Manifest.permission.POST_NOTIFICATIONS)) {
                olympusVaultSharedPreference.olympusVaultNotificationRequest =
                    (System.currentTimeMillis() / 1000) + 259200
                olympusVaultNavigateToSuccess(olympusVaultUrl)
            } else {
                olympusVaultNavigateToSuccess(olympusVaultUrl)
            }
        }
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        olympusVaultLoadBinding = FragmentLoadOlympusVaultBinding.bind(view)

        olympusVaultLoadBinding.olympusVaultGrandButton.setOnClickListener {
            val olympusVaultPermission = Manifest.permission.POST_NOTIFICATIONS
            olympusVaultRequestNotificationPermission.launch(olympusVaultPermission)
            olympusVaultSharedPreference.olympusVaultNotificationRequestedBefore = true
        }

        olympusVaultLoadBinding.olympusVaultSkipButton.setOnClickListener {
            olympusVaultSharedPreference.olympusVaultNotificationRequest =
                (System.currentTimeMillis() / 1000) + 259200
            olympusVaultNavigateToSuccess(olympusVaultUrl)
        }

        lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                olympusVaultLoadViewModel.olympusVaultHomeScreenState.collect {
                    when (it) {
                        is OlympusVaultLoadViewModel.OlympusVaultHomeScreenState.OlympusVaultLoading -> {

                        }

                        is OlympusVaultLoadViewModel.OlympusVaultHomeScreenState.OlympusVaultError -> {
                            requireActivity().startActivity(
                                Intent(
                                    requireContext(),
                                    MainActivity::class.java
                                )
                            )
                            requireActivity().finish()
                        }

                        is OlympusVaultLoadViewModel.OlympusVaultHomeScreenState.OlympusVaultSuccess -> {
                            if (Build.VERSION.SDK_INT > Build.VERSION_CODES.S_V2) {
                                val olympusVaultPermission = Manifest.permission.POST_NOTIFICATIONS
                                val olympusVaultPermissionRequestedBefore = olympusVaultSharedPreference.olympusVaultNotificationRequestedBefore

                                if (ContextCompat.checkSelfPermission(requireContext(), olympusVaultPermission) == PackageManager.PERMISSION_GRANTED) {
                                    olympusVaultNavigateToSuccess(it.data)
                                } else if (!olympusVaultPermissionRequestedBefore && (System.currentTimeMillis() / 1000 > olympusVaultSharedPreference.olympusVaultNotificationRequest)) {
                                    // первый раз — показываем UI для запроса
                                    olympusVaultLoadBinding.olympusVaultNotiGroup.visibility = View.VISIBLE
                                    olympusVaultLoadBinding.olympusVaultLoadingGroup.visibility = View.GONE
                                    olympusVaultUrl = it.data
                                } else if (shouldShowRequestPermissionRationale(olympusVaultPermission)) {
                                    // временный отказ — через 3 дня можно показать
                                    if (System.currentTimeMillis() / 1000 > olympusVaultSharedPreference.olympusVaultNotificationRequest) {
                                        olympusVaultLoadBinding.olympusVaultNotiGroup.visibility = View.VISIBLE
                                        olympusVaultLoadBinding.olympusVaultLoadingGroup.visibility = View.GONE
                                        olympusVaultUrl = it.data
                                    } else {
                                        olympusVaultNavigateToSuccess(it.data)
                                    }
                                } else {
                                    // навсегда отклонено — просто пропускаем
                                    olympusVaultNavigateToSuccess(it.data)
                                }
                            } else {
                                olympusVaultNavigateToSuccess(it.data)
                            }
                        }

                        OlympusVaultLoadViewModel.OlympusVaultHomeScreenState.OlympusVaultNotInternet -> {
                            olympusVaultLoadBinding.olympusVaultStateGroup.visibility = View.VISIBLE
                            olympusVaultLoadBinding.olympusVaultLoadingGroup.visibility = View.GONE
                        }
                    }
                }
            }
        }
    }


    private fun olympusVaultNavigateToSuccess(data: String) {
        findNavController().navigate(
            R.id.action_olympusVaultLoadFragment_to_olympusVaultV,
            bundleOf(OLYMPUS_VAULT_D to data)
        )
    }

    companion object {
        const val OLYMPUS_VAULT_D = "olympusVaultData"
    }
}