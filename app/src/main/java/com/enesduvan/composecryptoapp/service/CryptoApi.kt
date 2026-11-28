package com.enesduvan.composecryptoapp.service

import retrofit2.http.GET


interface CryptoApi {
    @GET("https://api.coinpaprika.com/v1/tickers")
    suspend fun getCryptoList(): List<CryptoModel>
    @GET("https://api.coinpaprika.com/v1/tickers/{id}")
    suspend fun getCryptoDetails(id: String): CryptoModel
}
