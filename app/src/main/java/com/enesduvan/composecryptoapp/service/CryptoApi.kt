package com.enesduvan.composecryptoapp.service

import retrofit2.http.GET
import retrofit2.http.Path

interface CryptoApi {
    @GET("tickers")
    suspend fun getCryptoList(): List<CryptoModel>

    @GET("tickers/{id}")
    suspend fun getCryptoDetails(@Path("id") id: String): CryptoModel
}
