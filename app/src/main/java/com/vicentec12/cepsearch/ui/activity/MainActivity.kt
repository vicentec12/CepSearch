package com.vicentec12.cepsearch.ui.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.vicentec12.cepsearch.ui.screens.address.AddressRoute
import com.vicentec12.cepsearch.ui.theme.CepSearchTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CepSearchTheme {
                AddressRoute()
            }
        }
    }
}
