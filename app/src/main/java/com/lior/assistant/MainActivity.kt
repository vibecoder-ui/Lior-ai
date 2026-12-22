package com.lior.assistant

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.lior.assistant.overlay.FloatingService

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val bg = Color(0xFF080D18)
            var overlayAllowed by remember { mutableStateOf(Settings.canDrawOverlays(this)) }
            MaterialTheme(colorScheme = darkColorScheme()) {
                Column(
                    modifier = Modifier.fillMaxSize()
                        .background(Brush.verticalGradient(listOf(bg, Color(0xFF111D33))))
                        .padding(24.dp),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text("LIOR", color = Color(0xFFB9D8FF), style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    Text("Intelligence that illuminates.", color = Color(0xFFB8C2D5))
                    Spacer(Modifier.height(32.dp))
                    Card(
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF17243A)),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Column(Modifier.padding(20.dp)) {
                            Text("Floating assistant", color = Color.White, fontWeight = FontWeight.SemiBold)
                            Spacer(Modifier.height(8.dp))
                            Text(
                                "Allow display over other apps, then start LIOR's floating orb.",
                                color = Color(0xFFB8C2D5)
                            )
                            Spacer(Modifier.height(18.dp))
                            Button(
                                onClick = {
                                    if (!Settings.canDrawOverlays(this@MainActivity)) {
                                        val intent = Intent(
                                            Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                                            Uri.parse("package:$packageName")
                                        )
                                        startActivity(intent)
                                    } else {
                                        startService(Intent(this@MainActivity, FloatingService::class.java))
                                    }
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(if (overlayAllowed) "Start LIOR orb" else "Grant overlay permission")
                            }
                            Spacer(Modifier.height(8.dp))
                            TextButton(
                                onClick = {
                                    overlayAllowed = Settings.canDrawOverlays(this@MainActivity)
                                    if (overlayAllowed) startService(Intent(this@MainActivity, FloatingService::class.java))
                                }
                            ) { Text("I've granted permission") }
                        }
                    }
                    Spacer(Modifier.height(20.dp))
                    Text("Version 0.1.0 • Early prototype", color = Color(0xFF77869E), style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}
