package com.saitawngpha.taisexagenary

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.saitawngpha.taisexagenary.core.theme.AppTheme
import com.saitawngpha.taisexagenary.core.theme.TaiSexagenaryTheme
import com.saitawngpha.taisexagenary.navigation.AppShell

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            TaiSexagenaryTheme {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(AppTheme.background),
                    color = androidx.compose.ui.graphics.Color.Transparent,
                ) {
                    AppShell()
                }
            }
        }
    }
}
