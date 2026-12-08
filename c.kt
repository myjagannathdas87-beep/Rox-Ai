package com.roxai.assistant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF061426)
private val Panel = Color(0xFF0D2740)
private val Cyan = Color(0xFF55DFFF)
private val Muted = Color(0xFF9FC4D8)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { RoxApp() }
    }
}

@Composable
fun RoxApp() {
    var transcript by remember { mutableStateOf("ROX: Hello! I am Rox AI. How can I help you?") }
    var status by remember { mutableStateOf("READY") }
    MaterialTheme(colorScheme = darkColorScheme(
        background = Bg, surface = Panel, primary = Cyan,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Surface(Modifier.fillMaxSize(), color = Bg) {
            Column(
                Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically) {
                    Column {
                        Text("◈ ROX AI", color = Cyan, fontSize = 25.sp, fontWeight = FontWeight.ExtraBold)
                        Text("PERSONAL AI ASSISTANT", color = Muted, fontSize = 10.sp, letterSpacing = 2.sp)
                    }
                    AssistChip(onClick = { status = "ONLINE" }, label = { Text(status) },
                        leadingIcon = { Icon(Icons.Default.Circle, null, tint = Color(0xFF55E6A5), modifier = Modifier.size(9.dp)) })
                }

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    FeatureTile("LIVE CAMERA", Icons.Default.CameraAlt, Modifier.weight(1f)) {
                        transcript = "ROX: Camera feature will be connected in the next development stage."
                    }
                    FeatureTile("SHARE SCREEN", Icons.Default.ScreenShare, Modifier.weight(1f)) {
                        transcript = "ROX: Screen sharing requires your Android permission."
                    }
                }

                PanelCard {
                    Text("TRANSCRIPT", color = Cyan, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                    Text(transcript, color = Color.White, fontSize = 14.sp, modifier = Modifier.padding(top = 9.dp))
                }

                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceEvenly) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
                        FeatureTile("MEMORY", Icons.Default.Psychology, Modifier.fillMaxWidth()) { transcript = "ROX: Memory settings are planned for a later stage." }
                        Spacer(Modifier.height(8.dp))
                        FeatureTile("CHAT", Icons.Default.Chat, Modifier.fillMaxWidth()) { transcript = "ROX: Chat screen will be connected next." }
                        Spacer(Modifier.height(8.dp))
                        FeatureTile("SOUL", Icons.Default.Favorite, Modifier.fillMaxWidth()) { transcript = "ROX: Personality settings are planned." }
                        Spacer(Modifier.height(8.dp))
                        FeatureTile("SETTINGS", Icons.Default.Settings, Modifier.fillMaxWidth()) { transcript = "ROX: Settings screen is planned." }
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            Modifier.size(142.dp).clip(CircleShape)
                                .background(Brush.radialGradient(listOf(Color(0xFF61E8FF), Color(0xFF176A9D), Color(0xFF09233F))))
                                .border(2.dp, Cyan.copy(alpha = .8f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("ROX", color = Color.White, fontSize = 29.sp, fontWeight = FontWeight.Black)
                        }
                        Text("AI CORE", color = Cyan, fontSize = 11.sp, letterSpacing = 2.sp, modifier = Modifier.padding(top = 8.dp))
                        Button(onClick = { status = "STOPPED"; transcript = "ROX: Assistant stopped." },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8D2944)),
                            modifier = Modifier.padding(top = 12.dp)) {
                            Icon(Icons.Default.Stop, null); Spacer(Modifier.width(5.dp)); Text("STOP AI")
                        }
                    }
                }

                PanelCard {
                    Text("TODAY HEADLINES", color = Cyan, fontWeight = FontWeight.Bold, fontSize = 12.sp, letterSpacing = 1.sp)
                    Text("News feed will appear here after a news source is connected.", color = Muted, fontSize = 12.sp, modifier = Modifier.padding(top = 7.dp))
                }
                PanelCard {
                    Text("TODAY TASKS", color = Cyan, fontWeight = FontWeight.Bold, fontSize = 12.sp, letterSpacing = 1.sp)
                    Text("Your reminders and tasks will appear here.", color = Muted, fontSize = 12.sp, modifier = Modifier.padding(top = 7.dp))
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(onClick = { transcript = "ROX: Microphone and speech recognition will be connected in the next stage." },
                        modifier = Modifier.weight(1f)) {
                        Icon(Icons.Default.Mic, null); Spacer(Modifier.width(6.dp)); Text("TALK")
                    }
                    OutlinedButton(onClick = { transcript = "ROX: Ready for your next command." },
                        modifier = Modifier.weight(1f)) { Text("RESET") }
                }
                Text("ROX AI • BUILD 0.1.0 • UI STARTER", color = Muted, fontSize = 9.sp,
                    textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp))
            }
        }
    }
}

@Composable
fun PanelCard(content: @Composable ColumnScope.() -> Unit) {
    Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp))
        .background(Panel).border(1.dp, Cyan.copy(alpha = .35f), RoundedCornerShape(16.dp))
        .padding(14.dp), content = content)
}

@Composable
fun FeatureTile(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector,
                modifier: Modifier = Modifier, onClick: () -> Unit) {
    OutlinedButton(onClick = onClick, modifier = modifier.heightIn(min = 54.dp),
        shape = RoundedCornerShape(12.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, Cyan.copy(alpha = .5f)),
        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 9.dp),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)) {
        Icon(icon, null, tint = Cyan, modifier = Modifier.size(17.dp))
        Spacer(Modifier.width(7.dp))
        Text(title, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    }
}
