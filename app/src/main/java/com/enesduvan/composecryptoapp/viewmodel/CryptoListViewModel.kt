package com.enesduvan.composecryptoapp.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.enesduvan.composecryptoapp.service.CryptoApiService
import com.enesduvan.composecryptoapp.service.CryptoModel
import com.enesduvan.composecryptoapp.service.sampleCryptos
import kotlinx.coroutines.launch

class CryptoListViewModel : ViewModel() {
    val crypto = MutableLiveData<List<CryptoModel>>(sampleCryptos)
    val cryptoError = MutableLiveData(false)
    val cryptoLoading = MutableLiveData(false)
    private val cryptoApiService = CryptoApiService()
    private var allCryptos = sampleCryptos
    private var searchQuery = ""

    init {
        refeshData()
    }

    fun refeshData() {
        viewModelScope.launch {
            cryptoLoading.value = true
            cryptoError.value = false
            try {
                allCryptos = cryptoApiService.getData().take(20)
                applySearch()
            } catch (e: Exception) {
                cryptoError.value = true
                e.printStackTrace()
            } finally {
                cryptoLoading.value = false
            }
        }
    }

    fun searchData(value: String) {
        searchQuery = value.trim()
        applySearch()
    }

    private fun applySearch() {
        crypto.value = if (searchQuery.isBlank()) {
            allCryptos
        } else {
            allCryptos.filter { coin ->
                coin.name.contains(searchQuery, ignoreCase = true) ||
                        coin.symbol.contains(searchQuery, ignoreCase = true)
            }
        }
    }
}