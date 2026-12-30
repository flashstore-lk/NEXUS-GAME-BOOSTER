
package com.nexus.gamebooster

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat

private val BG = Color(0xFF090D1B)
private val CARD = Color(0xFF151C31)
private val CYAN = Color(0xFF54E7F2)
private val PURPLE = Color(0xFF9B83FF)
private val MUTED = Color(0xFF9AA7C2)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    background = BG,
                    surface = CARD,
                    primary = CYAN,
                    secondary = PURPLE,
                    onBackground = Color.White,
                    onSurface = Color.White
                )
            ) {
                var tab by remember { mutableIntStateOf(0) }

                Scaffold(
                    containerColor = BG,
                    bottomBar = {
                        NavigationBar(
                            containerColor = CARD
                        ) {
                            val labels = listOf(
                                "Home",
                                "Games",
                                "Monitor",
                                "Settings"
                            )

                            val icons = listOf(
                                Icons.Rounded.Home,
                                Icons.Rounded.SportsEsports,
                                Icons.Rounded.MonitorHeart,
                                Icons.Rounded.Settings
                            )

                            labels.forEachIndexed { index, label ->

                                NavigationBarItem(
                                    selected = tab == index,
                                    onClick = {
                                        tab = index
                                    },
                                    icon = {
                                        Icon(
                                            icons[index],
                                            contentDescription = label
                                        )
                                    },
                                    label = {
                                        Text(
                                            label,
                                            fontSize = 10.sp
                                        )
                                    },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = CYAN,
                                        selectedTextColor = CYAN,
                                        indicatorColor = CYAN.copy(alpha = 0.12f),
                                        unselectedIconColor = MUTED
                                    )
                                )
                            }
                        }
                    }
                ) { innerPadding ->

                    // FIX: Scaffold PaddingValues converted to Modifier
                    val contentModifier = Modifier.padding(innerPadding)

                    when (tab) {

                        0 -> Home(contentModifier)

                        1 -> Games(contentModifier)

                        2 -> Monitor(contentModifier)

                        else -> SettingsPage(contentModifier) {

                            if (!Settings.canDrawOverlays(this)) {

                                startActivity(
                                    Intent(
                                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                                        Uri.parse("package:$packageName")
                                    )
                                )

                            } else {

                                ContextCompat.startForegroundService(
                                    this,
                                    Intent(this, HudService::class.java)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun Page(
    mod: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = mod
            .fillMaxSize()
            .background(BG)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(15.dp),
        content = content
    )
}

@Composable
private fun Tile(
    title: String,
    value: String,
    sub: String,
    icon: ImageVector,
    mod: Modifier = Modifier
) {
    Column(
        modifier = mod
            .background(CARD, RoundedCornerShape(20.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(7.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = CYAN,
            modifier = Modifier.size(23.dp)
        )

        Text(
            title,
            color = MUTED,
            fontSize = 11.sp
        )

        Text(
            value,
            color = Color.White,
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            sub,
            color = MUTED,
            fontSize = 10.sp
        )
    }
}

@Composable
private fun Home(mod: Modifier) {

    val ctx = androidx.compose.ui.platform.LocalContext.current

    val battery = BatteryInfo.read(ctx)
    val network = NetworkInfo.read(ctx)

    Page(mod) {

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    "NEXUS",
                    color = CYAN,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 3.sp
                )

                Text(
                    "GAME BOOSTER",
                    color = Color.White,
                    fontSize = 23.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }

            Text(
                "● READY",
                color = CYAN,
                fontSize = 11.sp
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        listOf(
                            Color(0xFF173A52),
                            Color(0xFF29204D)
                        )
                    ),
                    RoundedCornerShape(26.dp)
                )
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                "YOUR GAME SPACE",
                color = Color.White.copy(alpha = 0.7f),
                fontSize = 11.sp,
                letterSpacing = 2.sp
            )

            Text(
                "Ready to play?",
                color = Color.White,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                "A quick look at your device status",
                color = Color.White.copy(alpha = 0.7f),
                fontSize = 12.sp
            )

            Spacer(Modifier.height(16.dp))

            Button(
                onClick = {
                    // Device status is displayed below.
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = CYAN
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(15.dp)
            ) {
                Icon(
                    Icons.Rounded.Bolt,
                    contentDescription = null,
                    tint = BG
                )

                Spacer(Modifier.width(7.dp))

                Text(
                    "QUICK CHECK",
                    color = BG,
                    fontWeight = FontWeight.ExtraBold
                )
            }

            Text(
                "Status check only — no unsupported system tweaks.",
                color = Color.White.copy(alpha = 0.6f),
                fontSize = 10.sp
            )
        }

        Text(
            "DEVICE SNAPSHOT",
            color = MUTED,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.5.sp
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Tile(
                "Battery",
                battery.first,
                "Current level",
                Icons.Rounded.BatteryFull,
                Modifier.weight(1f)
            )

            Tile(
                "Network",
                network,
                "Connection",
                Icons.Rounded.Wifi,
                Modifier.weight(1f)
            )
        }

        Tile(
            "Battery temperature",
            battery.second,
            "Reported by Android",
            Icons.Rounded.Thermostat,
            Modifier.fillMaxWidth()
        )

        Text(
            "Made for smoother sessions ✦",
            color = PURPLE,
            fontWeight = FontWeight.SemiBold
        )

        Text(
            "Actual performance depends on your device and game.",
            color = MUTED,
            fontSize = 11.sp
        )
    }
}

@Composable
private fun Games(mod: Modifier) {

    val ctx = androidx.compose.ui.platform.LocalContext.current

    val apps = remember {
        GameApps.load(ctx)
    }

    Page(mod) {

        Text(
            "My Games",
            color = Color.White,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            "Installed apps you can launch",
            color = MUTED,
            fontSize = 12.sp
        )

        if (apps.isEmpty()) {

            Text(
                "No launchable apps found.",
                color = MUTED
            )

        } else {

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(9.dp)
            ) {

                items(apps.size) { index ->

                    val app = apps[index]

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                CARD,
                                RoundedCornerShape(16.dp)
                            )
                            .clickable {
                                app.intent?.let {
                                    ctx.startActivity(it)
                                }
                            }
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Icon(
                            Icons.Rounded.SportsEsports,
                            contentDescription = null,
                            tint = PURPLE
                        )

                        Spacer(Modifier.width(12.dp))

                        Text(
                            app.name,
                            color = Color.White,
                            modifier = Modifier.weight(1f)
                        )

                        Icon(
                            Icons.Rounded.PlayCircle,
                            contentDescription = "Launch game",
                            tint = CYAN
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun Monitor(mod: Modifier) {

    val ctx = androidx.compose.ui.platform.LocalContext.current

    val battery = BatteryInfo.read(ctx)
    val network = NetworkInfo.read(ctx)

    Page(mod) {

        Text(
            "Performance Lab",
            color = Color.White,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            "Device diagnostics available through Android",
            color = MUTED,
            fontSize = 12.sp
        )

        Tile(
            "Battery level",
            battery.first,
            "Battery status",
            Icons.Rounded.BatteryChargingFull,
            Modifier.fillMaxWidth()
        )

        Tile(
            "Battery temperature",
            battery.second,
            "Battery sensor reading",
            Icons.Rounded.DeviceThermostat,
            Modifier.fillMaxWidth()
        )

        Tile(
            "Network",
            network,
            "Active connection",
            Icons.Rounded.NetworkCheck,
            Modifier.fillMaxWidth()
        )

        Text(
            "FPS is not fabricated. Per-game FPS measurement may not be available to ordinary apps.",
            color = MUTED,
            fontSize = 11.sp
        )
    }
}

@Composable
private fun SettingsPage(
    mod: Modifier,
    onHud: () -> Unit
) {

    Page(mod) {

        Text(
            "Settings",
            color = Color.White,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            "Personalise your game space",
            color = MUTED,
            fontSize = 12.sp
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    CARD,
                    RoundedCornerShape(18.dp)
                )
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    "Floating HUD",
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold
                )

                Text(
                    "Display a small overlay",
                    color = MUTED,
                    fontSize = 11.sp
                )
            }

            Button(
                onClick = onHud,
                colors = ButtonDefaults.buttonColors(
                    containerColor = PURPLE
                )
            ) {
                Text("Enable")
            }
        }

        Text(
            "Android asks for overlay permission before showing the HUD.",
            color = MUTED,
            fontSize = 11.sp
        )

        Text(
            "Privacy",
            color = CYAN,
            fontWeight = FontWeight.Bold
        )

        Text(
            "This starter does not upload personal data.",
            color = MUTED,
            fontSize = 12.sp
        )

        Text(
            "Version 1.0.0 • Android 10+",
            color = MUTED,
            fontSize = 11.sp
        )
    }
}
