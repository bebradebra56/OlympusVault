package com.olumsvalit.softcl.rtgjoro.presentation.ui.load

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.olumsvalit.softcl.rtgjoro.data.shar.OlympusVaultSharedPreference
import com.olumsvalit.softcl.rtgjoro.data.utils.OlympusVaultSystemService
import com.olumsvalit.softcl.rtgjoro.domain.usecases.OlympusVaultGetAllUseCase
import com.olumsvalit.softcl.rtgjoro.presentation.app.OlympusVaultAppsFlyerState
import com.olumsvalit.softcl.rtgjoro.presentation.app.OlympusVaultApplication
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class OlympusVaultLoadViewModel(
    private val olympusVaultGetAllUseCase: OlympusVaultGetAllUseCase,
    private val olympusVaultSharedPreference: OlympusVaultSharedPreference,
    private val olympusVaultSystemService: OlympusVaultSystemService
) : ViewModel() {

    private val _olympusVaultHomeScreenState: MutableStateFlow<OlympusVaultHomeScreenState> =
        MutableStateFlow(OlympusVaultHomeScreenState.OlympusVaultLoading)
    val olympusVaultHomeScreenState = _olympusVaultHomeScreenState.asStateFlow()

    private var olympusVaultGetApps = false


    init {
        viewModelScope.launch {
            when (olympusVaultSharedPreference.olympusVaultAppState) {
                0 -> {
                    if (olympusVaultSystemService.olympusVaultIsOnline()) {
                        OlympusVaultApplication.olympusVaultConversionFlow.collect {
                            when(it) {
                                OlympusVaultAppsFlyerState.OlympusVaultDefault -> {}
                                OlympusVaultAppsFlyerState.OlympusVaultError -> {
                                    olympusVaultSharedPreference.olympusVaultAppState = 2
                                    _olympusVaultHomeScreenState.value =
                                        OlympusVaultHomeScreenState.OlympusVaultError
                                    olympusVaultGetApps = true
                                }
                                is OlympusVaultAppsFlyerState.OlympusVaultSuccess -> {
                                    if (!olympusVaultGetApps) {
                                        olympusVaultGetData(it.olympusVaultData)
                                        olympusVaultGetApps = true
                                    }
                                }
                            }
                        }
                    } else {
                        _olympusVaultHomeScreenState.value =
                            OlympusVaultHomeScreenState.OlympusVaultNotInternet
                    }
                }
                1 -> {
                    if (olympusVaultSystemService.olympusVaultIsOnline()) {
                        if (OlympusVaultApplication.OLYMPUS_VAULT_FB_LI != null) {
                            _olympusVaultHomeScreenState.value =
                                OlympusVaultHomeScreenState.OlympusVaultSuccess(
                                    OlympusVaultApplication.OLYMPUS_VAULT_FB_LI.toString()
                                )
                        } else if (System.currentTimeMillis() / 1000 > olympusVaultSharedPreference.olympusVaultExpired) {
                            Log.d(OlympusVaultApplication.OLYMPUS_VAULT_MAIN_TAG, "Current time more then expired, repeat request")
                            OlympusVaultApplication.olympusVaultConversionFlow.collect {
                                when(it) {
                                    OlympusVaultAppsFlyerState.OlympusVaultDefault -> {}
                                    OlympusVaultAppsFlyerState.OlympusVaultError -> {
                                        _olympusVaultHomeScreenState.value =
                                            OlympusVaultHomeScreenState.OlympusVaultSuccess(
                                                olympusVaultSharedPreference.olympusVaultSavedUrl
                                            )
                                        olympusVaultGetApps = true
                                    }
                                    is OlympusVaultAppsFlyerState.OlympusVaultSuccess -> {
                                        if (!olympusVaultGetApps) {
                                            olympusVaultGetData(it.olympusVaultData)
                                            olympusVaultGetApps = true
                                        }
                                    }
                                }
                            }
                        } else {
                            Log.d(OlympusVaultApplication.OLYMPUS_VAULT_MAIN_TAG, "Current time less then expired, use saved url")
                            _olympusVaultHomeScreenState.value =
                                OlympusVaultHomeScreenState.OlympusVaultSuccess(
                                    olympusVaultSharedPreference.olympusVaultSavedUrl
                                )
                        }
                    } else {
                        _olympusVaultHomeScreenState.value =
                            OlympusVaultHomeScreenState.OlympusVaultNotInternet
                    }
                }
                2 -> {
                    _olympusVaultHomeScreenState.value =
                        OlympusVaultHomeScreenState.OlympusVaultError
                }
            }
        }
    }


    private suspend fun olympusVaultGetData(conversation: MutableMap<String, Any>?) {
        val olympusVaultData = olympusVaultGetAllUseCase.invoke(conversation)
        if (olympusVaultSharedPreference.olympusVaultAppState == 0) {
            if (olympusVaultData == null) {
                olympusVaultSharedPreference.olympusVaultAppState = 2
                _olympusVaultHomeScreenState.value =
                    OlympusVaultHomeScreenState.OlympusVaultError
            } else {
                olympusVaultSharedPreference.olympusVaultAppState = 1
                olympusVaultSharedPreference.apply {
                    olympusVaultExpired = olympusVaultData.olympusVaultExpires
                    olympusVaultSavedUrl = olympusVaultData.olympusVaultUrl
                }
                _olympusVaultHomeScreenState.value =
                    OlympusVaultHomeScreenState.OlympusVaultSuccess(olympusVaultData.olympusVaultUrl)
            }
        } else  {
            if (olympusVaultData == null) {
                _olympusVaultHomeScreenState.value =
                    OlympusVaultHomeScreenState.OlympusVaultSuccess(olympusVaultSharedPreference.olympusVaultSavedUrl)
            } else {
                olympusVaultSharedPreference.apply {
                    olympusVaultExpired = olympusVaultData.olympusVaultExpires
                    olympusVaultSavedUrl = olympusVaultData.olympusVaultUrl
                }
                _olympusVaultHomeScreenState.value =
                    OlympusVaultHomeScreenState.OlympusVaultSuccess(olympusVaultData.olympusVaultUrl)
            }
        }
    }


    sealed class OlympusVaultHomeScreenState {
        data object OlympusVaultLoading : OlympusVaultHomeScreenState()
        data object OlympusVaultError : OlympusVaultHomeScreenState()
        data class OlympusVaultSuccess(val data: String) : OlympusVaultHomeScreenState()
        data object OlympusVaultNotInternet: OlympusVaultHomeScreenState()
    }
}