package com.olumsvalit.softcl.rtgjoro.domain.usecases

import android.util.Log
import com.olumsvalit.softcl.rtgjoro.data.repo.OlympusVaultRepository
import com.olumsvalit.softcl.rtgjoro.data.utils.OlympusVaultPushToken
import com.olumsvalit.softcl.rtgjoro.data.utils.OlympusVaultSystemService
import com.olumsvalit.softcl.rtgjoro.domain.model.OlympusVaultEntity
import com.olumsvalit.softcl.rtgjoro.domain.model.OlympusVaultParam
import com.olumsvalit.softcl.rtgjoro.presentation.app.OlympusVaultApplication

class OlympusVaultGetAllUseCase(
    private val olympusVaultRepository: OlympusVaultRepository,
    private val olympusVaultSystemService: OlympusVaultSystemService,
    private val olympusVaultPushToken: OlympusVaultPushToken,
) {
    suspend operator fun invoke(conversion: MutableMap<String, Any>?) : OlympusVaultEntity?{
        val params = OlympusVaultParam(
            olympusVaultLocale = olympusVaultSystemService.olympusVaultGetLocale(),
            olympusVaultPushToken = olympusVaultPushToken.olympusVaultGetToken(),
            olympusVaultAfId = olympusVaultSystemService.olympusVaultGetAppsflyerId()
        )
        Log.d(OlympusVaultApplication.OLYMPUS_VAULT_MAIN_TAG, "Params for request: $params")
        return olympusVaultRepository.olympusVaultGetClient(params, conversion)
    }



}