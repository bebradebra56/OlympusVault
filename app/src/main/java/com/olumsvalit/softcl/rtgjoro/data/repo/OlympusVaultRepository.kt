package com.olumsvalit.softcl.rtgjoro.data.repo

import android.util.Log
import com.olumsvalit.softcl.rtgjoro.domain.model.OlympusVaultEntity
import com.olumsvalit.softcl.rtgjoro.domain.model.OlympusVaultParam
import com.olumsvalit.softcl.rtgjoro.presentation.app.OlympusVaultApplication.Companion.OLYMPUS_VAULT_MAIN_TAG
import com.google.gson.Gson
import com.google.gson.JsonElement
import com.google.gson.JsonObject
import okhttp3.OkHttpClient
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.awaitResponse
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface OlympusVaultApi {
    @Headers("Content-Type: application/json")
    @POST("config.php")
    fun olympusVaultGetClient(
        @Body jsonString: JsonObject,
    ): Call<OlympusVaultEntity>
}


private const val OLYMPUS_VAULT_MAIN = "https://ollympusvault.com/"
class OlympusVaultRepository {

    suspend fun olympusVaultGetClient(
        olympusVaultParam: OlympusVaultParam,
        olympusVaultConversion: MutableMap<String, Any>?
    ): OlympusVaultEntity? {
        val gson = Gson()
        val api = olympusVaultGetApi(OLYMPUS_VAULT_MAIN, null)

        val olympusVaultJsonObject = gson.toJsonTree(olympusVaultParam).asJsonObject
        olympusVaultConversion?.forEach { (key, value) ->
            val element: JsonElement = gson.toJsonTree(value)
            olympusVaultJsonObject.add(key, element)
        }
        return try {
            val olympusVaultRequest: Call<OlympusVaultEntity> = api.olympusVaultGetClient(
                jsonString = olympusVaultJsonObject,
            )
            val olympusVaultResult = olympusVaultRequest.awaitResponse()
            Log.d(OLYMPUS_VAULT_MAIN_TAG, "Retrofit: Result code: ${olympusVaultResult.code()}")
            if (olympusVaultResult.code() == 200) {
                Log.d(OLYMPUS_VAULT_MAIN_TAG, "Retrofit: Get request success")
                Log.d(OLYMPUS_VAULT_MAIN_TAG, "Retrofit: Code = ${olympusVaultResult.code()}")
                Log.d(OLYMPUS_VAULT_MAIN_TAG, "Retrofit: ${olympusVaultResult.body()}")
                olympusVaultResult.body()
            } else {
                null
            }
        } catch (e: java.lang.Exception) {
            Log.d(OLYMPUS_VAULT_MAIN_TAG, "Retrofit: Get request failed")
            Log.d(OLYMPUS_VAULT_MAIN_TAG, "Retrofit: ${e.message}")
            null
        }
    }


    private fun olympusVaultGetApi(url: String, client: OkHttpClient?) : OlympusVaultApi {
        val retrofit = Retrofit.Builder()
            .baseUrl(url)
            .client(client ?: OkHttpClient.Builder().build())
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        return retrofit.create()
    }


}
