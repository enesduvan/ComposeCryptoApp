package com.enesduvan.composecryptoapp.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.enesduvan.composecryptoapp.service.CryptoApiService
import com.enesduvan.composecryptoapp.service.CryptoModel
import kotlinx.coroutines.launch

class CryptoListViewModel : ViewModel() {
    val crypto = MutableLiveData<List<CryptoModel>>()
    val cryptoError = MutableLiveData<Boolean>()
    val cryptoLoading = MutableLiveData<Boolean>()
    private val cryptoApiService = CryptoApiService()
    init{
        refeshData()
    }
    fun refeshData(){
        viewModelScope.launch {
            cryptoLoading.value = true
            cryptoError.value = false
            try {
                val cryptoList = cryptoApiService.getData().take(20)
                crypto.value = cryptoList
                cryptoError.value = false
            } catch (e: Exception) {
                cryptoError.value = true
                e.printStackTrace()
            } finally {
                cryptoLoading.value = false
            }
        }
    }
}