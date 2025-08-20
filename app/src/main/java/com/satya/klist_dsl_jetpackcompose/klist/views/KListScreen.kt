package com.satya.klist_dsl_jetpackcompose.klist.views

import android.widget.Toast
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.satya.klist_dsl_jetpackcompose.klist.KList
import com.satya.klist_dsl_jetpackcompose.klist.models.Coin

@Composable
fun HomeScreen(coinList: List<Coin>, modifier: Modifier) {
    val context = LocalContext.current
    Surface(modifier = modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        KList.padding(16.dp)
            .header("Top Gainers")
            .items(coinList) { coin ->
                KListItem(
                    coin = coin,
                    onClick = {
                        Toast.makeText(context, coin.name, Toast.LENGTH_SHORT).show()
                    }
                )
            }
            .dividers() // optional bonus
            .clickable { any ->
            }
            .render()
    }
}
