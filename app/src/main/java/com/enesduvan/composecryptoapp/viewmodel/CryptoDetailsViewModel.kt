package com.enesduvan.composecryptoapp.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.MutableLiveData
import kotlinx.coroutines.launch
import androidx.lifecycle.viewModelScope
import com.enesduvan.composecryptoapp.service.CryptoApiService
import com.enesduvan.composecryptoapp.service.CryptoModel

class CryptoDetailsViewModel : ViewModel() {
    val selectedCrypto = MutableLiveData<CryptoModel?>()
    val isLoading = MutableLiveData<Boolean>()
    val errorMessage = MutableLiveData<String?>()
    private val cryptoApiService = CryptoApiService()

    fun loadCrypto(id: String) {
        viewModelScope.launch {
            isLoading.value = true
            errorMessage.value = null
            try {
                selectedCrypto.value = cryptoApiService.getDetails(id)
            } catch (e: Exception) {
                selectedCrypto.value = null
                errorMessage.value = e.message ?: "Kripto bilgileri alınamadı."
                Log.e("CryptoDetails", "Kripto bilgileri alınamadı. ID: $id", e)
            } finally {
                isLoading.value = false
            }
        }
    }
}