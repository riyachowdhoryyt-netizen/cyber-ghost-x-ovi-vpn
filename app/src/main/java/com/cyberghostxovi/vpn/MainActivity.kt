
package com.cyberghostxovi.vpn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val DarkBg = Color(0xFF07120F)
private val NeonGreen = Color(0xFF35E99A)
private val Panel = Color(0xFF14231E)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CyberGhostHome()
        }
    }
}

@Composable
fun CyberGhostHome() {
    var connected by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = DarkBg
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly
        ) {

            Text(
                "CYBER GHOST",
                color = NeonGreen,
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                "X OVI VPN",
                color = Color.White,
                fontSize = 22.sp
            )

            Box(
                modifier = Modifier
                    .size(210.dp)
                    .background(Panel, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Button(
                    onClick = { connected = !connected },
                    modifier = Modifier.size(145.dp),
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = NeonGreen,
                        contentColor = Color.Black
                    )
                ) {
                    Text(
                        if (connected) "CONNECTED"
                        else "CONNECT",
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Text(
                if (connected) "Demo mode: no VPN tunnel"
                else "Ready to connect",
                color = if (connected) NeonGreen
                        else Color.LightGray
            )

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Panel
                ),
                shape = RoundedCornerShape(18.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp)
                ) {
                    Text(
                        "GLOBAL SERVERS",
                        color = NeonGreen,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(12.dp))

                    Text(
                        "🌍 100 Countries planned",
                        color = Color.White
                    )

                    Text(
                        "🛡 WireGuard protocol",
                        color = Color.White
                    )

                    Text(
                        "FREE VPN ACCESS",
                        color = NeonGreen
                    )
                }
            }

            Text(
                "CYBER GHOST X OVI VPN",
                color = Color.Gray,
                fontSize = 12.sp
            )
        }
    }
}
