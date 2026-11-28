package com.enesduvan.composecryptoapp.service

import com.google.gson.annotations.SerializedName
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

data class CryptoModel(
    val id: String,
    val name: String,
    val symbol: String,
    @SerializedName("quotes")
    val price: Quotes,
)

data class Quotes(
    val USD: CurrencyData
)

data class CurrencyData(
    val price: Double,
)

class CryptoApiService {
    private val BASE_URL = "https://api.coinpaprika.com/v1/"
    private val api = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(CryptoApi::class.java)

    suspend fun getData(): List<CryptoModel> {
        return api.getCryptoList()
    }

    suspend fun getDetails(id: String): CryptoModel {
        return api.getCryptoDetails(id)
    }
}

val sampleCryptos = listOf(
    CryptoModel("1", "Bitcoin", "BTC", Quotes(CurrencyData(67432.50))),
    CryptoModel("2", "Ethereum", "ETH", Quotes(CurrencyData(3521.80))),
    CryptoModel("3", "USD Coin", "USDC", Quotes(CurrencyData(1.00))),
    CryptoModel("4", "Solana", "SOL", Quotes(CurrencyData(178.24))),
    CryptoModel("5", "Cardano", "ADA", Quotes(CurrencyData(0.62)))
)
