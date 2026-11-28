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
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.enesduvan.composecryptoapp.service.sampleCryptos
import java.util.Locale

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
fun DetailsScreen(CryptoId: String, CryptoPrice: String, navController: NavController) {
    val crypto = sampleCryptos.firstOrNull { it.id == CryptoId }
    val index = sampleCryptos.indexOf(crypto).coerceAtLeast(0)
    val price = crypto?.price ?: CryptoPrice.toDoubleOrNull()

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

        if (crypto != null) {
            Column(
                modifier = Modifier.fillMaxWidth().weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(Modifier.height(64.dp))
                Box(
                    modifier = Modifier
                        .size(76.dp)
                        .clip(CircleShape)
                        .background(CoinColors[index % CoinColors.size].copy(alpha = 0.16f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        crypto.symbol.take(1),
                        color = CoinColors[index % CoinColors.size],
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(Modifier.height(18.dp))
                Text(crypto.name, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(6.dp))
                Text(crypto.symbol, color = MutedText, fontSize = 14.sp)
                Spacer(Modifier.height(28.dp))
                Text(
                    price?.let { "$" + String.format(Locale.US, "%,.2f", it) } ?: "—",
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
                    Text(crypto.symbol, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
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
                        price?.let { "$" + String.format(Locale.US, "%,.2f", it) } ?: "—",
                        color = Color.White,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Spacer(Modifier.weight(1f))
            }
        }
    }
}
