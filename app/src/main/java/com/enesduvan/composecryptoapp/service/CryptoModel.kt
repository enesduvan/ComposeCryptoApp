package com.enesduvan.composecryptoapp.service

import retrofit2.Retrofit

data class CryptoModel(
    val id: String,
    val name: String,
    val symbol: String,
    val price: Double,
)
data class CryptoApiModel(
    val id: String,
    val name: String,
    val symbol: String,
    val quotes: Quotes
)

data class Quotes(
    val USD: CurrencyData
)

data class CurrencyData(
    val price: Double,
)
fun CryptoApiModel.toCryptoModel() = CryptoModel(
    id = this.id,
    name = this.name,
    symbol = this.symbol,
    price = this.quotes.USD.price,
)

class CryptoApiService{
    private val BASE_URL = "https://api.coinpaprika.com/v1/tickers"
    private val api = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create())
        .build()
        .create(CryptoApi::class.java)
    suspend fun getData() : List<CryptoModel> {

        return api.getCryptoList()
    }
}

val sampleCryptos = listOf(
    CryptoModel("1", "Bitcoin", "BTC", 67432.50),
    CryptoModel("2", "Ethereum", "ETH", 3521.80),
    CryptoModel("3", "USD Coin", "USDC", 1.00),
    CryptoModel("4", "Solana", "SOL", 178.24),
    CryptoModel("5", "Cardano", "ADA", 0.62)
)
