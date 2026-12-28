package com.greenmercy.mtamobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Night = Color(0xFF10151D)
private val Panel = Color(0xFF1B2430)
private val Accent = Color(0xFF36C98F)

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
                MtaHome()
            }
        }
    }
}

@Composable
private fun MtaHome() {
    var address by remember { mutableStateOf("") }
    var port by remember { mutableStateOf("22003") }
    var nickname by remember { mutableStateOf("") }
    var status by remember {
        mutableStateOf("İstemci altyapısı hazırlanıyor. Henüz oyun motoru bağlı değil.")
    }

    Surface(modifier = Modifier.fillMaxSize(), color = Night) {
        Column(
            modifier = Modifier.fillMaxSize().padding(22.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Text("MTA MOBILE X", color = Accent, fontSize = 14.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Text("San Andreas Multiplayer", color = Color.White, fontSize = 29.sp, fontWeight = FontWeight.ExtraBold)
            Spacer(Modifier.height(8.dp))
            Text("Mobil MTA istemcisi için ilk geliştirme sürümü", color = Color.LightGray, fontSize = 14.sp)
            Spacer(Modifier.height(28.dp))

            Column(
                modifier = Modifier.fillMaxWidth()
                    .background(Panel, RoundedCornerShape(18.dp))
                    .padding(18.dp)
            ) {
                Text("SUNUCUYA BAĞLAN", color = Color.White, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(12.dp))
                OutlinedTextField(
                    value = address,
                    onValueChange = { address = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Sunucu IP / adres") },
                    singleLine = true
                )
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = port,
                        onValueChange = { port = it.filter(Char::isDigit).take(5) },
                        modifier = Modifier.weight(1f),
                        label = { Text("Port") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = nickname,
                        onValueChange = { nickname = it.take(24) },
                        modifier = Modifier.weight(1.5f),
                        label = { Text("Oyuncu adı") },
                        singleLine = true
                    )
                }
                Spacer(Modifier.height(16.dp))
                Button(
                    onClick = {
                        status = when {
                            address.isBlank() -> "Devam etmek için sunucu adresini gir."
                            nickname.isBlank() -> "Devam etmek için oyuncu adını gir."
                            else -> "Sunucu bağlantısı henüz etkin değil. Önce MTA protokolü ve oyun motoru entegre edilecek."
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Accent),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("BAĞLAN", color = Night, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.height(12.dp))
                Text(status, color = Color(0xFFB8C5D3), fontSize = 12.sp)
            }

            Spacer(Modifier.height(22.dp))
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Text("MTA Mobile X • Android • v0.1.0", color = Color.Gray, fontSize = 11.sp)
            }
        }
    }
}
