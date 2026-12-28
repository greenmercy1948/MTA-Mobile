
package com.greenmercy.mtamobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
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
private val PanelLight = Color(0xFF19251C)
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
    var page by remember { mutableStateOf("home") }

    var serverIp by remember { mutableStateOf("") }
    var serverPort by remember { mutableStateOf("22003") }
    var nickname by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("") }

    var gyroMode by remember { mutableStateOf("Nişan") }
    var graphics by remember { mutableStateOf("Performans") }
    var fps by remember { mutableStateOf(60f) }
    var shadows by remember { mutableStateOf(false) }
    var vibration by remember { mutableStateOf(true) }
    var showFps by remember { mutableStateOf(true) }
    var aimAssist by remember { mutableStateOf(false) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Green,
            background = Background,
            surface = Panel,
            onBackground = White,
            onSurface = White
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
                    .padding(20.dp)
            ) {
                Header(
                    page = page,
                    onHome = { page = "home" }
                )

                Spacer(Modifier.height(24.dp))

                when (page) {
                    "home" -> HomePage(
                        onServers = { page = "servers" },
                        onProfile = { page = "profile" },
                        onSettings = { page = "settings" }
                    )

                    "servers" -> ServersPage(
                        serverIp = serverIp,
                        onIpChange = { serverIp = it },
                        serverPort = serverPort,
                        onPortChange = { serverPort = it },
                        nickname = nickname,
                        onNicknameChange = { nickname = it },
                        status = status,
                        onConnect = {
                            status = if (
                                serverIp.isBlank() ||
                                serverPort.isBlank() ||
                                nickname.isBlank()
                            ) {
                                "Lütfen tüm alanları doldur."
                            } else {
                                "Bağlantı altyapısı henüz hazırlanıyor."
                            }
                        },
                        onBack = { page = "home" }
                    )

                    "settings" -> SettingsPage(
                        gyroMode = gyroMode,
                        onGyroChange = { gyroMode = it },
                        graphics = graphics,
                        onGraphicsChange = { graphics = it },
                        fps = fps,
                        onFpsChange = { fps = it },
                        shadows = shadows,
                        onShadowsChange = { shadows = it },
                        vibration = vibration,
                        onVibrationChange = { vibration = it },
                        showFps = showFps,
                        onShowFpsChange = { showFps = it },
                        aimAssist = aimAssist,
                        onAimAssistChange = { aimAssist = it },
                        onBack = { page = "home" }
                    )

                    "profile" -> ProfilePage(
                        nickname = nickname,
                        onNicknameChange = { nickname = it },
                        onBack = { page = "home" }
                    )
                }

                Spacer(Modifier.height(28.dp))

                Text(
                    text = "GREENSA  •  DEVELOPED BY GREENMERCY",
                    color = Muted,
                    fontSize = 10.sp,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

                Spacer(Modifier.height(12.dp))
            }
        }
    }
}

@Composable
fun Header(
    page: String,
    onHome: () -> Unit
) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    "GreenSA",
                    fontSize = 34.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Green
                )
                Text(
                    "MOBILE GAMING EXPERIENCE",
                    fontSize = 9.sp,
                    color = Muted,
                    letterSpacing = 2.sp
                )
            }

            Box(
                modifier = Modifier
                    .size(46.dp)
                    .background(PanelLight, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text("GS", color = Green, fontWeight = FontWeight.ExtraBold)
            }
        }

        Spacer(Modifier.height(18.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            NavigationItem("ANA SAYFA", page == "home", onHome)
            NavigationItem("SUNUCULAR", page == "servers") {
                // Ana sayfa üzerinden sunuculara gidilebilir.
            }
            NavigationItem("AYARLAR", page == "settings") {
                // Ana sayfa üzerinden ayarlara gidilebilir.
            }
        }
    }
}

@Composable
fun NavigationItem(
    title: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .background(
                if (selected) Green.copy(alpha = 0.15f) else Panel,
                RoundedCornerShape(10.dp)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 10.dp)
    ) {
        Text(
            title,
            color = if (selected) Green else Muted,
            fontSize = 9.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun HomePage(
    onServers: () -> Unit,
    onProfile: () -> Unit,
    onSettings: () -> Unit
) {
    Column {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Panel, RoundedCornerShape(22.dp))
                .padding(22.dp)
        ) {
            Column {
                Text(
                    "HOŞ GELDİN",
                    color = Green,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )

                Spacer(Modifier.height(10.dp))

                Text(
                    "GreenSA dünyasına hazır mısın?",
                    color = White,
                    fontSize = 23.sp,
                    fontWeight = FontWeight.ExtraBold
                )

                Spacer(Modifier.height(8.dp))

                Text(
                    "Kendi oyun deneyimini keşfet.",
                    color = Muted,
                    fontSize = 13.sp
                )

                Spacer(Modifier.height(22.dp))

                Button(
                    onClick = onServers,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Green
                    ),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(
                        "SUNUCULARI KEŞFET",
                        color = Color.Black,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }

        Spacer(Modifier.height(20.dp))

        Text(
            "HIZLI ERİŞİM",
            color = Green,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(12.dp))

        MenuCard(
            "OYUNCU PROFİLİ",
            "Oyuncu adını ve profil bilgilerini düzenle.",
            "01",
            onProfile
        )

        Spacer(Modifier.height(10.dp))

        MenuCard(
            "OYUN AYARLARI",
            "Grafik, FPS, kontrol ve jiroskop seçenekleri.",
            "02",
            onSettings
        )

        Spacer(Modifier.height(10.dp))

        MenuCard(
            "SUNUCU BAĞLANTISI",
            "IP adresi ve port ile bağlantı ekranını aç.",
            "03",
            onServers
        )

        Spacer(Modifier.height(22.dp))

        SettingsCard("PROJE DURUMU") {
            StatusLine("Arayüz", "Hazır", true)
            StatusLine("Ayar menüsü", "Hazır", true)
            StatusLine("Multiplayer", "Geliştirilecek", false)
            StatusLine("3D oyun motoru", "Geliştirilecek", false)
        }
    }
}

@Composable
fun MenuCard(
    title: String,
    description: String,
    number: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Panel, RoundedCornerShape(15.dp))
            .clickable(onClick = onClick)
            .padding(17.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            number,
            color = Green,
            fontSize = 19.sp,
            fontWeight = FontWeight.ExtraBold
        )

        Spacer(Modifier.width(15.dp))

        Column(Modifier.weight(1f)) {
            Text(
                title,
                color = White,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp
            )
            Spacer(Modifier.height(4.dp))
            Text(description, color = Muted, fontSize = 11.sp)
        }

        Text("›", color = Green, fontSize = 27.sp)
    }
}

@Composable
fun ServersPage(
    serverIp: String,
    onIpChange: (String) -> Unit,
    serverPort: String,
    onPortChange: (String) -> Unit,
    nickname: String,
    onNicknameChange: (String) -> Unit,
    status: String,
    onConnect: () -> Unit,
    onBack: () -> Unit
) {
    Column {
        PageTitle("SUNUCU BAĞLANTISI", "Bağlanmak istediğin sunucunun bilgilerini gir.")

        Spacer(Modifier.height(18.dp))

        SettingsCard("BAĞLANTI BİLGİLERİ") {
            InputField(serverIp, onIpChange, "Sunucu IP Adresi")
            Spacer(Modifier.height(12.dp))
            InputField(
                serverPort,
                onPortChange,
                "Port",
                KeyboardType.Number
            )
            Spacer(Modifier.height(12.dp))
            InputField(nickname, onNicknameChange, "Oyuncu Adı")
        }

        Spacer(Modifier.height(18.dp))

        Button(
            onClick = onConnect,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Green
            ),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                "BAĞLAN",
                color = Color.Black,
                fontWeight = FontWeight.ExtraBold
            )
        }

        if (status.isNotBlank()) {
            Spacer(Modifier.height(14.dp))
            Text(status, color = Green, fontSize = 13.sp)
        }

        Spacer(Modifier.height(20.dp))

        SettingsCard("BİLGİ") {
            Text(
                "Bu ekran şu anda bağlantı bilgilerini toplar. Gerçek sunucu bağlantısı için oyun istemcisi ve ağ protokolü henüz entegre edilmelidir.",
                color = Muted,
                fontSize = 12.sp
            )
        }

        Spacer(Modifier.height(22.dp))
        BackButton(onBack)
    }
}

@Composable
fun SettingsPage(
    gyroMode: String,
    onGyroChange: (String) -> Unit,
    graphics: String,
    onGraphicsChange: (String) -> Unit,
    fps: Float,
    onFpsChange: (Float) -> Unit,
    shadows: Boolean,
    onShadowsChange: (Boolean) -> Unit,
    vibration: Boolean,
    onVibrationChange: (Boolean) -> Unit,
    showFps: Boolean,
    onShowFpsChange: (Boolean) -> Unit,
    aimAssist: Boolean,
    onAimAssistChange: (Boolean) -> Unit,
    onBack: () -> Unit
) {
    Column {
        PageTitle("OYUN AYARLARI", "Oyun deneyimini kendi tercihlerine göre düzenle.")

        Spacer(Modifier.height(18.dp))

        SettingsCard("GRAFİK KALİTESİ") {
            OptionButton(
                listOf("Performans", "Dengeli", "Yüksek"),
                graphics,
                onGraphicsChange
            )
        }

        Spacer(Modifier.height(14.dp))

        SettingsCard("FPS HEDEFİ") {
            Text(
                "${fps.toInt()} FPS",
                color = Green,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Slider(
                value = fps,
                onValueChange = onFpsChange,
                valueRange = 30f..120f,
                steps = 2,
                colors = SliderDefaults.colors(
                    thumbColor = Green,
                    activeTrackColor = Green
                )
            )

            Text(
                "Bu değer arayüz tercihidir; gerçek FPS sınırı oyun motoruna bağlanmalıdır.",
                color = Muted,
                fontSize = 11.sp
            )
        }

        Spacer(Modifier.height(14.dp))

        SettingsCard("KONTROLLER") {
            Text(
                "Jiroskop modu",
                color = White,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(10.dp))

            OptionButton(
                listOf("Kapalı", "Nişan", "Tam kontrol"),
                gyroMode,
                onGyroChange
            )

            HorizontalDivider(
                modifier = Modifier.padding(vertical = 14.dp),
                color = Color.DarkGray
            )

            SettingSwitch("Titreşim", vibration, onVibrationChange)
            SettingSwitch("Nişan yardımı", aimAssist, onAimAssistChange)
        }

        Spacer(Modifier.height(14.dp))

        SettingsCard("GÖRÜNTÜ SEÇENEKLERİ") {
            SettingSwitch("Gölge efektleri", shadows, onShadowsChange)
            SettingSwitch("FPS göstergesi", showFps, onShowFpsChange)
        }

        Spacer(Modifier.height(22.dp))
        BackButton(onBack)
    }
}

@Composable
fun ProfilePage(
    nickname: String,
    onNicknameChange: (String) -> Unit,
    onBack: () -> Unit
) {
    Column {
        PageTitle("OYUNCU PROFİLİ", "GreenSA oyuncu bilgilerini düzenle.")

        Spacer(Modifier.height(18.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Panel, RoundedCornerShape(20.dp))
                .padding(22.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .size(82.dp)
                        .background(Green.copy(alpha = 0.15f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "GS",
                        color = Green,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                Spacer(Modifier.height(14.dp))

                Text(
                    nickname.ifBlank { "Oyuncu" },
                    color = White,
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold
                )

                Text("GREENSA PLAYER", color = Green, fontSize = 10.sp)
            }
        }

        Spacer(Modifier.height(18.dp))

        SettingsCard("OYUNCU ADI") {
            InputField(
                nickname,
                onNicknameChange,
                "Yeni oyuncu adı"
            )
        }

        Spacer(Modifier.height(22.dp))
        BackButton(onBack)
    }
}

@Composable
fun PageTitle(title: String, description: String) {
    Column {
        Text(
            title,
            color = White,
            fontSize = 23.sp,
            fontWeight = FontWeight.ExtraBold
        )
        Spacer(Modifier.height(6.dp))
        Text(description, color = Muted, fontSize = 12.sp)
    }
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
            .padding(17.dp)
    ) {
        Text(
            title,
            color = Green,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(13.dp))
        content()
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
            unfocusedTextColor = White,
            cursorColor = Green
        )
    )
}

@Composable
fun OptionButton(
    options: List<String>,
    selected: String,
    onSelect: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        options.forEach { option ->
            val active = selected == option

            OutlinedButton(
                onClick = { onSelect(option) },
                modifier = Modifier.fillMaxWidth(),
                border = BorderStroke(
                    1.dp,
                    if (active) Green else Color.DarkGray
                ),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = if (active) {
                        Green.copy(alpha = 0.13f)
                    } else {
                        Color.Transparent
                    }
                ),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(
                    option,
                    color = if (active) Green else White
                )
            }
        }
    }
}

@Composable
fun SettingSwitch(
    title: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, color = White, fontSize = 13.sp)

        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Green,
                checkedTrackColor = Green.copy(alpha = 0.35f)
            )
        )
    }
}

@Composable
fun StatusLine(
    title: String,
    value: String,
    ready: Boolean
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(title, color = White, fontSize = 12.sp)
        Text(
            value,
            color = if (ready) Green else Muted,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun BackButton(onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp),
        border = BorderStroke(1.dp, Green),
        shape = RoundedCornerShape(12.dp)
    ) {
        Text("GERİ DÖN", color = Green, fontWeight = FontWeight.Bold)
    }
}
