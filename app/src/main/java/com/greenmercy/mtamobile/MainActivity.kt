
package com.greenmercy.mtamobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Night = Color(0xFF090F0C)
private val Panel = Color(0xFF142019)
private val Accent = Color(0xFF42D392)
private val Muted = Color(0xFFA8B8AE)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = Accent,
                    background = Night,
                    surface = Panel
                )
            ) {
                GreenSAHome()
            }
        }
    }
}

@Composable
private fun GreenSAHome() {
    var address by remember { mutableStateOf("") }
    var port by remember { mutableStateOf("22003") }
    var nickname by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("Sunucu bilgilerini gir.") }
    var settings by remember { mutableStateOf(false) }
    var gyro by remember { mutableStateOf("Nişan") }
    var graphics by remember { mutableStateOf("Dengeli") }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Night
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(22.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                "GREENSA",
                color = Accent,
                fontSize = 16.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 4.sp
            )

            Spacer(Modifier.height(12.dp))

            Text(
                if (settings) "OYUN AYARLARI"
                else "San Andreas\nMultiplayer",
                color = Color.White,
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Spacer(Modifier.height(24.dp))

            if (!settings) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Panel, RoundedCornerShape(20.dp))
                        .padding(18.dp)
                ) {
                    Text("SUNUCUYA BAĞLAN", color = Accent)

                    Spacer(Modifier.height(14.dp))

                    OutlinedTextField(
                        value = address,
                        onValueChange = { address = it },
                        label = { Text("Sunucu IP / adres") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Spacer(Modifier.height(10.dp))

                    OutlinedTextField(
                        value = port,
                        onValueChange = {
                            port = it.filter(Char::isDigit).take(5)
                        },
                        label = { Text("Port") },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        ),
                        singleLine = true
                    )

                    Spacer(Modifier.height(10.dp))

                    OutlinedTextField(
                        value = nickname,
                        onValueChange = { nickname = it.take(24) },
                        label = { Text("Oyuncu adı") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )

                    Spacer(Modifier.height(18.dp))

                    Button(
                        onClick = {
                            status = when {
                                address.isBlank() -> "Sunucu adresini gir."
                                nickname.isBlank() -> "Oyuncu adını gir."
                                port.toIntOrNull() !in 1..65535 ->
                                    "Geçerli bir port gir."
                                else ->
                                    "Arayüz hazır. Gerçek bağlantı için oyun motoru entegrasyonu gerekiyor."
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Accent
                        )
                    ) {
                        Text(
                            "BAĞLAN",
                            color = Night,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(Modifier.height(12.dp))

                    Text(status, color = Muted, fontSize = 12.sp)
                }
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Panel, RoundedCornerShape(20.dp))
                        .padding(18.dp)
                ) {
                    Text("JİROSKOP", color = Accent)

                    listOf("Kapalı", "Nişan", "Tam kontrol").forEach {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = gyro == it,
                                onClick = { gyro = it }
                            )
                            Text(it, color = Color.White)
                        }
                    }

                    Spacer(Modifier.height(16.dp))

                    Text("GRAFİK KALİTESİ", color = Accent)

                    listOf("Performans", "Dengeli", "Yüksek").forEach {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = graphics == it,
                                onClick = { graphics = it }
                            )
                            Text(it, color = Color.White)
                        }
                    }
                }
            }

            Spacer(Modifier.height(18.dp))

            OutlinedButton(
                onClick = { settings = !settings },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text(
                    if (settings) "ANA EKRAN"
                    else "AYARLAR",
                    color = Accent
                )
            }

            Spacer(Modifier.height(24.dp))

            Text(
                "Geliştirici: greenmercy",
                color = Muted,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontSize = 12.sp
            )
        }
    }
}
