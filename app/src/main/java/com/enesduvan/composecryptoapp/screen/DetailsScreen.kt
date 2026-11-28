package com.enesduvan.composecryptoapp.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.enesduvan.composecryptoapp.service.CryptoModel
import java.util.Locale
import com.enesduvan.composecryptoapp.viewmodel.CryptoDetailsViewModel
private val ScreenBackground = Color(0xFF0B1020)
private val MutedText = Color(0xFF8F9BB3)
private val CoinColors = listOf(
    Color(0xFFF7931A),
    Color(0xFF627EEA),
    Color(0xFF2775CA),
    Color(0xFF14B8A6),
    Color(0xFFB88CFF)
)

@Composable
fun DetailsScreen(CryptoId: String, CryptoPrice: String, navController: NavController,viewModel: CryptoDetailsViewModel) {
    val crypto by viewModel.selectedCrypto.observeAsState(initial = null)
    val isLoading by viewModel.isLoading.observeAsState(initial = false)
    val errorMessage by viewModel.errorMessage.observeAsState(initial = null)

    LaunchedEffect(CryptoId) {
        viewModel.loadCrypto(CryptoId)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ScreenBackground)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = { navController.popBackStack() }) {
                Text("‹", color = Color.White, fontSize = 34.sp, lineHeight = 34.sp)
            }
            Text(
                "Varlık detayı",
                modifier = Modifier.weight(1f).padding(end = 44.dp),
                color = Color.White,
                fontSize = 17.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        Column(
            modifier = Modifier.fillMaxWidth().weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            when {
                isLoading -> {
                    Spacer(Modifier.weight(1f))
                    CircularProgressIndicator(color = Color.White)
                    Spacer(Modifier.weight(1f))
                }
                crypto != null -> {
                    val selectedCrypto = crypto!!
                    val price = selectedCrypto.price.USD.price
                    val colorIndex = (selectedCrypto.symbol.hashCode() and Int.MAX_VALUE) % CoinColors.size

                    Spacer(Modifier.height(64.dp))
                    Box(
                        modifier = Modifier
                            .size(76.dp)
                            .clip(CircleShape)
                            .background(CoinColors[colorIndex].copy(alpha = 0.16f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            selectedCrypto.symbol.take(1),
                            color = CoinColors[colorIndex],
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(Modifier.height(18.dp))
                    Text(selectedCrypto.name, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(6.dp))
                    Text(selectedCrypto.symbol, color = MutedText, fontSize = 14.sp)
                    Spacer(Modifier.height(28.dp))
                    Text(
                        "$" + String.format(Locale.US, "%,.2f", price),
                        color = Color.White,
                        fontSize = 34.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(28.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .background(Color(0xFF141B2D))
                            .padding(18.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Sembol", color = MutedText, fontSize = 14.sp)
                        Text(selectedCrypto.symbol, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                    }
                    Spacer(Modifier.height(10.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .background(Color(0xFF141B2D))
                            .padding(18.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Fiyat", color = MutedText, fontSize = 14.sp)
                        Text(
                            "$" + String.format(Locale.US, "%,.2f", price),
                            color = Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Spacer(Modifier.weight(1f))
                }
                errorMessage != null -> {
                    Spacer(Modifier.weight(1f))
                    Text(errorMessage!!, color = Color(0xFFFF7185), fontSize = 14.sp)
                    Spacer(Modifier.weight(1f))
                }
                else -> {
                    Spacer(Modifier.weight(1f))
                    Text("Kripto bilgisi bulunamadı.", color = MutedText, fontSize = 14.sp)
                    Spacer(Modifier.weight(1f))
                }
            }
        }
    }
}
