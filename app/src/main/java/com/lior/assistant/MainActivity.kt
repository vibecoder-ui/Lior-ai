package com.lior.assistant

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lior.assistant.overlay.FloatingService

private val Ink = Color(0xFF080808)
private val Panel = Color(0xFF141414)
private val Red = Color(0xFFE02020)
private val SoftWhite = Color(0xFFF4F1F1)
private val Muted = Color(0xFF969092)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var overlayAllowed by remember { mutableStateOf(Settings.canDrawOverlays(this)) }
            MaterialTheme(
                colorScheme = darkColorScheme(
                    background = Ink,
                    surface = Panel,
                    primary = Red,
                    onPrimary = Color.White,
                    onBackground = SoftWhite,
                    onSurface = SoftWhite
                )
            ) {
                Box(
                    modifier = Modifier.fillMaxSize()
                        .background(Brush.verticalGradient(listOf(Color(0xFF191011), Ink, Ink)))
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp, vertical = 28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier.size(38.dp).background(Red, RoundedCornerShape(12.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("L", color = Color.White, fontWeight = FontWeight.Black, fontSize = 23.sp)
                                }
                                Spacer(Modifier.width(11.dp))
                                Column {
                                    Text("LIOR", color = SoftWhite, fontWeight = FontWeight.Black, fontSize = 20.sp, letterSpacing = 3.sp)
                                    Text("PERSONAL INTELLIGENCE", color = Muted, fontSize = 8.sp, letterSpacing = 1.4.sp)
                                }
                            }
                            Surface(
                                color = Color(0xFF211516),
                                shape = RoundedCornerShape(50),
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF5A2528))
                            ) {
                                Text("EARLY ACCESS", color = Color(0xFFFF7777), fontSize = 9.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 11.dp, vertical = 7.dp))
                            }
                        }

                        Spacer(Modifier.height(42.dp))

                        Box(contentAlignment = Alignment.Center, modifier = Modifier.size(190.dp)) {
                            Box(Modifier.size(184.dp).border(1.dp, Color(0xFF4A1B1F), CircleShape))
                            Box(Modifier.size(150.dp).border(1.dp, Color(0xFF762329), CircleShape))
                            Box(
                                Modifier.size(112.dp).shadow(24.dp, CircleShape).background(
                                    Brush.radialGradient(listOf(Color(0xFFFF5555), Red, Color(0xFF690B12))),
                                    CircleShape
                                ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("L", color = Color.White, fontSize = 52.sp, fontWeight = FontWeight.Black)
                            }
                            Box(Modifier.align(Alignment.TopEnd).size(10.dp).background(Color(0xFFFF6B6B), CircleShape))
                        }

                        Spacer(Modifier.height(24.dp))
                        Text("Intelligence that", color = SoftWhite, fontSize = 27.sp, fontWeight = FontWeight.SemiBold)
                        Text("illuminates.", color = Red, fontSize = 27.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(10.dp))
                        Text(
                            "Your assistant, one tap away.",
                            color = Muted,
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center
                        )

                        Spacer(Modifier.height(34.dp))

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(22.dp),
                            colors = CardDefaults.cardColors(containerColor = Panel),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF302326))
                        ) {
                            Column(Modifier.padding(20.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Box(Modifier.size(8.dp).background(if (overlayAllowed) Color(0xFF58C98B) else Red, CircleShape))
                                    Spacer(Modifier.width(9.dp))
                                    Text("FLOATING ASSISTANT", color = SoftWhite, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                                }
                                Spacer(Modifier.height(10.dp))
                                Text(
                                    if (overlayAllowed) "LIOR is ready to appear over your apps." else "Give LIOR permission to appear over other apps.",
                                    color = Muted,
                                    fontSize = 13.sp,
                                    lineHeight = 19.sp
                                )
                                Spacer(Modifier.height(18.dp))
                                Button(
                                    onClick = {
                                        if (!Settings.canDrawOverlays(this@MainActivity)) {
                                            startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName")))
                                        } else {
                                            startService(Intent(this@MainActivity, FloatingService::class.java))
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth().height(52.dp),
                                    shape = RoundedCornerShape(14.dp),
                                    colors = ButtonDefaults.buttonColors(containerColor = Red)
                                ) {
                                    Text(if (overlayAllowed) "LAUNCH LIOR" else "ENABLE OVERLAY ACCESS", fontWeight = FontWeight.Bold, letterSpacing = 0.7.sp)
                                }
                                if (!overlayAllowed) {
                                    TextButton(
                                        onClick = {
                                            overlayAllowed = Settings.canDrawOverlays(this@MainActivity)
                                            if (overlayAllowed) startService(Intent(this@MainActivity, FloatingService::class.java))
                                        },
                                        modifier = Modifier.align(Alignment.CenterHorizontally)
                                    ) { Text("I've enabled permission", color = Muted, fontSize = 12.sp) }
                                }
                            }
                        }

                        Spacer(Modifier.weight(1f))
                        Text("VERSION 0.1.0  •  FOUNDATION BUILD", color = Color(0xFF61595B), fontSize = 9.sp, letterSpacing = 1.2.sp)
                    }
                }
            }
        }
    }
}
