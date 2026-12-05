package com.nexusremote.controller

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF050914)
private val Panel = Color(0xFF0B1A2B)
private val Neon = Color(0xFF28C8FF)
private val Soft = Color(0xFFB7D9EA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { NexusApp() }
    }
}

@Composable
fun NexusApp() {
    var pairingCode by remember { mutableStateOf("") }
    MaterialTheme(colorScheme = darkColorScheme(
        background = Bg, surface = Panel, primary = Neon,
        onBackground = Color.White, onSurface = Color.White
    )) {
        Surface(modifier = Modifier.fillMaxSize(), color = Bg) {
            Column(
                modifier = Modifier.fillMaxSize().padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Text("NEXUS REMOTE", color = Neon, fontSize = 25.sp, fontWeight = FontWeight.Black)
                Text("CONTROLLER  •  SECURE DEVICE PAIRING", color = Soft, fontSize = 11.sp)
                Card(colors = CardDefaults.cardColors(containerColor = Panel),
                    shape = RoundedCornerShape(18.dp)) {
                    Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("PAIR A DEVICE", color = Neon, fontWeight = FontWeight.Bold)
                        Text("Enter the one-time code shown on the Monitor phone.", color = Soft)
                        if (true) {
                            OutlinedTextField(
                                value = pairingCode,
                                onValueChange = { pairingCode = it },
                                label = { Text("Pairing code") },
                                singleLine = true
                            )
                            Button(onClick = { }, enabled = pairingCode.isNotBlank()) {
                                Text("REQUEST PAIRING")
                            }
                        } else {
                            Text("•••• ••••", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                            Button(onClick = { }) { Text("GENERATE DEMO CODE") }
                            Text("Demo only — backend pairing is not connected yet.", color = Soft, fontSize = 11.sp)
                        }
                    }
                }
                Text("DEVICE FEATURES", color = Neon, fontWeight = FontWeight.Bold)
                val features = listOf("Location • consent required", "Contacts • permission required",
                    "Files • user-selected access", "Battery status", "Camera • visible user action",
                    "Microphone • visible user action", "SMS / call history • restricted by Android")
                features.forEach { feature ->
                    Card(colors = CardDefaults.cardColors(containerColor = Panel),
                        shape = RoundedCornerShape(12.dp)) {
                        Row(Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text("◇", color = Neon, fontSize = 20.sp)
                            Spacer(Modifier.width(10.dp))
                            Text(feature, color = Color.White, fontSize = 13.sp)
                        }
                    }
                }
                Spacer(Modifier.weight(1f))
                Text("NEXUS REMOTE • Consent-first prototype", color = Soft, fontSize = 10.sp)
            }
        }
    }
}
