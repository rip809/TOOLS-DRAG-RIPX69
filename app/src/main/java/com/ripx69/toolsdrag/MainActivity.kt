package com.ripx69.toolsdrag

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { App() }
    }
}

@Composable
fun App() {
    val context = LocalContext.current
    var crosshair by remember { mutableStateOf(false) }
    var gameMode by remember { mutableStateOf(false) }
    var drag by remember { mutableFloatStateOf(70f) }

    Column(
        modifier = Modifier.fillMaxSize().background(Color(0xFF0B0B12))
            .verticalScroll(rememberScrollState()).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("TOOLS DRAG", color = Color.White, fontSize = 34.sp, fontWeight = FontWeight.Bold)
        Text("RIPX69", color = Color(0xFF00E5FF), fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(32.dp))

        Text("Crosshair Overlay", color = Color.White, fontSize = 18.sp)
        Switch(checked = crosshair, onCheckedChange = {
            crosshair = it
            if (it) {
                if (!Settings.canDrawOverlays(context)) {
                    context.startActivity(Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:" + context.packageName)
                    ))
                } else {
                    context.startService(Intent(context, CrosshairService::class.java))
                }
            } else {
                context.stopService(Intent(context, CrosshairService::class.java))
            }
        })

        Spacer(Modifier.height(24.dp))
        Text("Game Mode (Ringanin HP)", color = Color.White, fontSize = 18.sp)
        Switch(checked = gameMode, onCheckedChange = {
            gameMode = it
            if (it) context.cacheDir.deleteRecursively()
        })
        if (gameMode) Text("Cache dibersihin, siap main 🔥", color = Color(0xFF00E676))

        Spacer(Modifier.height(32.dp))
        Text("Drag Ringan: ${drag.toInt()}", color = Color.White, fontSize = 18.sp)
        Slider(value = drag, onValueChange = { drag = it }, valueRange = 0f..100f)

        Spacer(Modifier.height(16.dp))
        Text("Sensitivity Rekomendasi:", color = Color(0xFF00E5FF), fontWeight = FontWeight.Bold)
        Text("Umum: ${(drag + 25).toInt().coerceAtMost(200)}", color = Color.White)
        Text("Red Dot: ${(drag + 15).toInt().coerceAtMost(200)}", color = Color.White)
        Text("Scope 2x: ${(drag + 5).toInt().coerceAtMost(200)}", color = Color.White)
        Text("Scope 4x: ${drag.toInt()}", color = Color.White)
        Text("DPI: ${(400 + drag * 2).toInt()}", color = Color.White)
        Text("Tombol Tembak: ${(45 - drag / 5).toInt()}%", color = Color.White)
    }
}
