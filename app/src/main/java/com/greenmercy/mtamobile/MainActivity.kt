
package com.greenmercy.mtamobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF080D0A)
private val Panel = Color(0xFF121B15)
private val Green = Color(0xFF39D353)
private val White = Color(0xFFF2F5F2)
private val Muted = Color(0xFF9BA89E)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GreenSAApp()
        }
    }
}

@Composable
fun GreenSAApp() {
    var currentPage by remember { mutableStateOf("home") }
    var serverIp by remember { mutableStateOf("") }
    var serverPort by remember { mutableStateOf("22003") }
    var nickname by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("") }

    var gyroMode by remember { mutableStateOf("Nişan") }
    var graphics by remember { mutableStateOf("Performans") }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Green,
            background = Background,
            surface = Panel
        )
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(28.dp))

                Text(
                    text = "GreenSA",
                    fontSize = 38.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Green
                )

                Text(
                    text = "MOBILE SAN ANDREAS EXPERIENCE",
                    fontSize = 10.sp,
                    color = Muted,
                    letterSpacing = 2.sp
                )

                Spacer(modifier = Modifier.height(32.dp))

                if (currentPage == "home") {
                    Text(
                        text = "Sunucuya Bağlan",
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold,
                        color = White
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    InputField(
                        value = serverIp,
                        onValueChange = { serverIp = it },
                        label = "Sunucu IP Adresi"
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    InputField(
                        value = serverPort,
                        onValueChange = { serverPort = it },
                        label = "Port",
                        keyboardType = KeyboardType.Number
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    InputField(
                        value = nickname,
                        onValueChange = { nickname = it },
                        label = "Oyuncu Adı"
                    )

                    Spacer(modifier = Modifier.height(22.dp))

                    Button(
                        onClick = {
                            status = if (
                                serverIp.isNotBlank() &&
                                serverPort.isNotBlank() &&
                                nickname.isNotBlank()
                            ) {
                                "Bağlantı sistemi henüz hazırlanıyor."
                            } else {
                                "Lütfen tüm alanları doldur."
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Green
                        )
                    ) {
                        Text(
                            "BAĞLAN",
                            color = Color.Black,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    }

                    if (status.isNotBlank()) {
                        Spacer(modifier = Modifier.height(14.dp))
                        Text(status, color = Green)
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    OutlinedButton(
                        onClick = { currentPage = "settings" },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("AYARLAR", color = White)
                    }
                } else {
                    Text(
                        text = "Oyun Ayarları",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = White
                    )

                    Spacer(modifier = Modifier.height(22.dp))

                    SettingsCard(title = "Jiroskop Modu") {
                        OptionButton(
                            options = listOf(
                                "Kapalı",
                                "Nişan",
                                "Tam kontrol"
                            ),
                            selected = gyroMode,
                            onSelect = { gyroMode = it }
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    SettingsCard(title = "Grafik Kalitesi") {
                        OptionButton(
                            options = listOf(
                                "Performans",
                                "Dengeli",
                                "Yüksek"
                            ),
                            selected = graphics,
                            onSelect = { graphics = it }
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    SettingsCard(title = "Performans") {
                        Text(
                            text = "GreenSA için performans optimizasyonları geliştirilecek.",
                            color = Muted,
                            fontSize = 13.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = { currentPage = "home" },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Green
                        ),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(
                            "GERİ DÖN",
                            color = Color.Black,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(38.dp))

                Text(
                    text = "Developed by greenmercy",
                    color = Muted,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
fun InputField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType
        ),
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Green,
            focusedLabelColor = Green,
            unfocusedBorderColor = Color.DarkGray,
            focusedTextColor = White,
            unfocusedTextColor = White
        )
    )
}

@Composable
fun SettingsCard(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Panel, RoundedCornerShape(16.dp))
            .padding(16.dp)
    ) {
        Text(
            text = title,
            color = Green,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        content()
    }
}

@Composable
fun OptionButton(
    options: List<String>,
    selected: String,
    onSelect: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        options.forEach { option ->
            val isSelected = selected == option

            OutlinedButton(
                onClick = { onSelect(option) },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = if (isSelected) {
                        Green.copy(alpha = 0.15f)
                    } else {
                        Color.Transparent
                    }
                ),
                border = androidx.compose.foundation.BorderStroke(
                    1.dp,
                    if (isSelected) Green else Color.DarkGray
                ),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(
                    text = option,
                    color = if (isSelected) Green else White
                )
            }
        }
    }
}
