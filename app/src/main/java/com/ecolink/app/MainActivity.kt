package com.ecolink.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.ecolink.app.ui.screens.SignUpScreen
import com.ecolink.app.ui.theme.EcoLinkTheme
import com.ecolink.app.ui.theme.EcoSurface

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EcoLinkTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = EcoSurface
                ) {
                    SignUpScreen(
                        onSignUpClick = { _, _, _, _ -> },
                        onLoginClick = {}
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SignUpScreenPreview() {
    EcoLinkTheme {
        SignUpScreen(
            onSignUpClick = { _, _, _, _ -> },
            onLoginClick = {}
        )
    }
}
