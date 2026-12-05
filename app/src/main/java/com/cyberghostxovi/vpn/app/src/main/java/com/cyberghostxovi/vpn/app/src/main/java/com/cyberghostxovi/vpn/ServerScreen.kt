
package com.cyberghostxovi.vpn

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class CountryServer(
    val flag: String,
    val name: String,
    val city: String
)

private val countries = listOf(
    CountryServer("🇺🇸", "United States", "New York"),
    CountryServer("🇬🇧", "United Kingdom", "London"),
    CountryServer("🇩🇪", "Germany", "Frankfurt"),
    CountryServer("🇫🇷", "France", "Paris"),
    CountryServer("🇯🇵", "Japan", "Tokyo"),
    CountryServer("🇸🇬", "Singapore", "Singapore"),
    CountryServer("🇧🇩", "Bangladesh", "Dhaka"),
    CountryServer("🇮🇳", "India", "Mumbai"),
    CountryServer("🇨🇦", "Canada", "Toronto"),
    CountryServer("🇳🇱", "Netherlands", "Amsterdam"),
    CountryServer("🇦🇺", "Australia", "Sydney"),
    CountryServer("🇰🇷", "South Korea", "Seoul")
)

@Composable
fun ServerScreen(
    onServerSelected: (CountryServer) -> Unit
) {
    var search by remember { mutableStateOf("") }

    val filtered = countries.filter {
        it.name.contains(search, ignoreCase = true) ||
        it.city.contains(search, ignoreCase = true)
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF07120F)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                "GLOBAL SERVERS",
                color = Color(0xFF35E99A),
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(8.dp))

            Text(
                "Choose your location",
                color = Color.LightGray
            )

            Spacer(Modifier.height(20.dp))

            OutlinedTextField(
                value = search,
                onValueChange = { search = it },
                label = { Text("Search country") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(Modifier.height(16.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(filtered) { server ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onServerSelected(server)
                            },
                        colors = CardDefaults.cardColors(
                            containerColor = Color(0xFF14231E)
                        ),
                        shape = RoundedCornerShape(15.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                server.flag,
                                fontSize = 30.sp
                            )

                            Spacer(Modifier.width(15.dp))

                            Column(
                                modifier = Modifier.weight(1f)
                            ) {
                                Text(
                                    server.name,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )

                                Text(
                                    server.city,
                                    color = Color.LightGray,
                                    fontSize = 12.sp
                                )
                            }

                            Text(
                                "SELECT",
                                color = Color(0xFF35E99A),
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}
