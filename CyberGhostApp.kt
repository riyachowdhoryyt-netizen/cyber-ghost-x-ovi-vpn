
package com.cyberghostxovi.vpn

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.foundation.layout.*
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
                    Text("← BACK")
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
