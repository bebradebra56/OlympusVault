package com.olumsvalit.softcl.rtgjoro.presentation.di

import com.olumsvalit.softcl.rtgjoro.data.repo.OlympusVaultRepository
import com.olumsvalit.softcl.rtgjoro.data.shar.OlympusVaultSharedPreference
import com.olumsvalit.softcl.rtgjoro.data.utils.OlympusVaultPushToken
import com.olumsvalit.softcl.rtgjoro.data.utils.OlympusVaultSystemService
import com.olumsvalit.softcl.rtgjoro.domain.usecases.OlympusVaultGetAllUseCase
import com.olumsvalit.softcl.rtgjoro.presentation.pushhandler.OlympusVaultPushHandler
import com.olumsvalit.softcl.rtgjoro.presentation.ui.load.OlympusVaultLoadViewModel
import com.olumsvalit.softcl.rtgjoro.presentation.ui.view.OlympusVaultViFun
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val olympusVaultModule = module {
    factory {
        OlympusVaultPushHandler()
    }
    single {
        OlympusVaultRepository()
    }
    single {
        OlympusVaultSharedPreference(get())
    }
    factory {
        OlympusVaultPushToken()
    }
    factory {
        OlympusVaultSystemService(get())
    }
    factory {
        OlympusVaultGetAllUseCase(
            get(), get(), get()
        )
    }
    factory {
        OlympusVaultViFun(get())
    }
    viewModel {
        OlympusVaultLoadViewModel(get(), get(), get())
    }
}