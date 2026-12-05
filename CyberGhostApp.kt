package com.cyberghostxovi.vpn.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

@Composable
fun CyberGhostApp() {
    var currentScreen by remember {
        mutableStateOf("home")
    }

    when (currentScreen) {
        "home" -> {
            Column {
                CyberGhostHome()
                Button(
                    onClick = {
                        currentScreen = "servers"
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("SELECT VPN SERVER")
                }
            }
        }

        "servers" -> {
            Column {
                TextButton(
                    onClick = {
                        currentScreen = "home"
                    }
                ) {
                    Text("<- BACK")
                }
                ServerScreen(
                    onServerSelected = {
                        currentScreen = "home"
                    }
                )
            }
        }
    }
}
