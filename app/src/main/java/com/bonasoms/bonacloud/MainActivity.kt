package com.bonasoms.bonacloud

import android.app.Activity
import android.content.Intent
import android.media.projection.MediaProjectionManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    private var sharing by mutableStateOf(false)
    private val screenConsent = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        val data = result.data
        if (result.resultCode == Activity.RESULT_OK && data != null) {
            val service = Intent(this, ScreenCaptureService::class.java).apply {
                action = ScreenCaptureService.ACTION_START
                putExtra(ScreenCaptureService.EXTRA_RESULT_CODE, result.resultCode)
                putExtra(ScreenCaptureService.EXTRA_DATA, data)
            }
            startForegroundService(service)
            sharing = true
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val bg = Color(0xFF08090D)
            val panel = Color(0xFF151821)
            MaterialTheme {
                Surface(Modifier.fillMaxSize(), color = bg) {
                    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Center) {
                        Text("BONA CLOUD", color = Color(0xFFB98CFF), fontSize = 13.sp)
                        Spacer(Modifier.height(10.dp))
                        Text("Your visual AI companion", color = Color.White, fontSize = 27.sp)
                        Spacer(Modifier.height(8.dp))
                        Text("A private companion for screen-based AI help. Screen capture starts only after you approve Android's system prompt.", color = Color(0xFFB7BBC8), fontSize = 14.sp)
                        Spacer(Modifier.height(26.dp))
                        Column(Modifier.fillMaxWidth().background(panel, RoundedCornerShape(20.dp)).padding(18.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("Screen sharing", color = Color.White, fontSize = 18.sp)
                                Spacer(Modifier.weight(1f))
                                Text(if (sharing) "ACTIVE" else "OFF", color = if (sharing) Color(0xFF8FE3B0) else Color(0xFF9CA3AF), fontSize = 12.sp)
                            }
                            Spacer(Modifier.height(8.dp))
                            Text("You can stop capture at any time. Captured frames are not sent to a server in this starter build.", color = Color(0xFFB7BBC8), fontSize = 13.sp)
                            Spacer(Modifier.height(16.dp))
                            Button(onClick = {
                                val manager = getSystemService(MEDIA_PROJECTION_SERVICE) as MediaProjectionManager
                                screenConsent.launch(manager.createScreenCaptureIntent())
                            }, enabled = !sharing, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF8D5BDB))) {
                                Text("Share screen")
                            }
                            Spacer(Modifier.height(8.dp))
                            OutlinedButton(onClick = {
                                startService(Intent(this@MainActivity, ScreenCaptureService::class.java).setAction(ScreenCaptureService.ACTION_STOP))
                                sharing = false
                            }, enabled = sharing, modifier = Modifier.fillMaxWidth()) {
                                Text("Stop sharing", color = Color.White)
                            }
                        }
                        Spacer(Modifier.height(18.dp))
                        Text("BONA Cloud • Android • v0.1.0", color = Color(0xFF777F90), fontSize = 12.sp)
                    }
                }
            }
        }
    }
}
