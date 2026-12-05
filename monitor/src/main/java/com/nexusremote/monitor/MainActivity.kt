package com.nexusremote.monitor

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
                Text("MONITOR  •  SECURE DEVICE PAIRING", color = Soft, fontSize = 11.sp)
                Card(colors = CardDefaults.cardColors(containerColor = Panel),
                    shape = RoundedCornerShape(18.dp)) {
                    Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("THIS DEVICE", color = Neon, fontWeight = FontWeight.Bold)
                        Text("Share a one-time pairing code with the Controller phone. Pairing must be approved on this device.", color = Soft)
                        if (false) {
                            OutlinedTextField(
                                value = pairingCode,
                                onValueChange = { pairingCode = it },
                                label = { Text("Pairing code") },
                                singleLine = true
                            )
                            Button(onClick = { }, enabled = pairingCode.isNotBlank()) {
