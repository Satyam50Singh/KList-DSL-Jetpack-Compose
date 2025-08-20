package com.satya.klist_dsl_jetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.satya.klist_dsl_jetpackcompose.klist.models.Coin
import com.satya.klist_dsl_jetpackcompose.klist.views.HomeScreen
import com.satya.klist_dsl_jetpackcompose.ui.theme.KListDSLJetpackComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KListDSLJetpackComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val sampleCoins = listOf(
                        Coin("Alpha", 102.25, 3.12),
                        Coin("Beta", 87.40, -0.45),
                        Coin("Gamma", 120.10, 1.76),
                        Coin("Delta", 54.80, -2.14),
                        Coin("Epsilon", 210.00, 4.33),
                        Coin("Zeta", 76.55, 0.92),
                        Coin("Eta", 132.40, -1.27),
                        Coin("Theta", 98.60, 2.05),
                        Coin("Iota", 65.75, -0.88),
                        Coin("Kappa", 185.30, 3.67)
                    )

                    HomeScreen(sampleCoins, Modifier.padding(innerPadding))
                }
            }
        }
    }
}
