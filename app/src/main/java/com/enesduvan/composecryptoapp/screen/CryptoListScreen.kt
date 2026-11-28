package com.enesduvan.composecryptoapp.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.enesduvan.composecryptoapp.viewmodel.CryptoListViewModel
import java.util.Locale

private val ScreenBackground = Color(0xFF0B1020)
private val CardBackground = Color(0xFF141B2D)
private val MutedText = Color(0xFF8F9BB3)
private val CoinColors = listOf(
    Color(0xFFF7931A),
    Color(0xFF627EEA),
    Color(0xFF2775CA),
    Color(0xFF14B8A6),
    Color(0xFFB88CFF)
)

@Composable
fun HomeScreen(navController: NavController, viewModel: CryptoListViewModel) {
    val cryptoList by viewModel.crypto.observeAsState(initial = emptyList())
    val isLoading by viewModel.cryptoLoading.observeAsState(initial = false)
    var searchText by remember { mutableStateOf("") }
    val displayList = cryptoList.take(20)
    PullToRefreshBox(

        isRefreshing = isLoading,
        onRefresh = { viewModel.refeshData() },
        modifier = Modifier
            .fillMaxSize()
    ) {

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(ScreenBackground)
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp)
        ) {
            item {
                Spacer(Modifier.height(24.dp))
                Text(
                    "Kripto varlıklar",
                    color = Color.White,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(6.dp))
                Text("${displayList.size} varlık", color = MutedText, fontSize = 14.sp)
                Spacer(Modifier.height(20.dp))
                SearchBar(
                    modifier = Modifier.fillMaxWidth(),
                    hint = "Coin adı veya sembolü ara",
                    value = searchText,
                    onChange = { query ->
                        searchText = query
                        viewModel.searchData(query)
                    }
                )
                Spacer(Modifier.height(16.dp))
            }

            if (isLoading) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = Color.White)
                    }
                }
            } else if (displayList.isEmpty()) {
                item {
                    Text(
                        "Aramanıza uygun kripto bulunamadı.",
                        modifier = Modifier.padding(vertical = 24.dp),
                        color = MutedText,
                        fontSize = 14.sp
                    )
                }
            } else {
                itemsIndexed(displayList, key = { _, crypto -> crypto.id }) { index, crypto ->
                    val priceValue = crypto.price.USD.price
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .background(CardBackground)
                            .clickable {
                                navController.navigate("DetailsScreen/${crypto.id}/${priceValue}")
                            }
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(CoinColors[index % CoinColors.size].copy(alpha = 0.16f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                crypto.symbol.take(1),
                                color = CoinColors[index % CoinColors.size],
                                fontSize = 19.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                crypto.name,
                                color = Color.White,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(Modifier.height(3.dp))
                            Text(crypto.symbol, color = MutedText, fontSize = 12.sp)
                        }
                        Text(
                            "$" + String.format(Locale.US, "%,.2f", priceValue),
                            color = Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Spacer(Modifier.height(10.dp))
                }
            }
        }
    }
}
@Composable
fun SearchBar(
    modifier: Modifier = Modifier,
    hint: String = "",
    value: String,
    onChange: (String) -> Unit
) {
    TextField(
        value = value,
        onValueChange = onChange,
        modifier = modifier.clip(RoundedCornerShape(16.dp)),
        placeholder = { Text(hint, color = MutedText, fontSize = 14.sp) },
        leadingIcon = { Text("⌕", color = MutedText, fontSize = 24.sp) },
        singleLine = true,
        shape = RoundedCornerShape(16.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = CardBackground,
            unfocusedContainerColor = CardBackground,
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            cursorColor = Color.White,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        )
    )
}
