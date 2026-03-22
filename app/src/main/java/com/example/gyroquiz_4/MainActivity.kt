package com.example.gyroquiz_4

import android.annotation.SuppressLint
import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.lifecycle.AndroidViewModel
import com.example.gyroquiz_4.ui.theme.Gyroquiz_4Theme
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Gyroquiz_4Theme {
                val viewmodel: Quizviewmodel by viewModels()
                mainpage(viewmodel)
            }
        }
    }
}

@SuppressLint("UnusedBoxWithConstraintsScope")
@Composable
fun mainpage(viewmodel: Quizviewmodel){
    val context = LocalContext.current
    val sensorManager = remember { context.getSystemService(Context.SENSOR_SERVICE) as SensorManager }
    var gyroX by remember { mutableFloatStateOf(0f) }
    var gyroY by remember { mutableFloatStateOf(0f) }
    var lastTimestamp by remember { mutableLongStateOf(0L) }
    var isInitialized by remember { mutableStateOf(false) }
    DisposableEffect(Unit) {
        val sensor = sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE)
        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent?) {
                if (event == null) return
                if (lastTimestamp != 0L) {
                    val dt = (event.timestamp - lastTimestamp) * 1.0e-9f
                    gyroY += event.values[0] * dt
                    gyroX += event.values[1] * dt }
                lastTimestamp = event.timestamp
                if (!isInitialized && lastTimestamp != 0L) isInitialized = true
            }
            override fun onAccuracyChanged(s: Sensor?, a: Int) {}
        }
        sensorManager.registerListener(listener, sensor, SensorManager.SENSOR_DELAY_GAME)
        onDispose { sensorManager.unregisterListener(listener) }
    }
    BoxWithConstraints(Modifier.fillMaxSize()) {
        val density = LocalDensity.current
        val midX = with(density) { maxWidth.toPx() } / 2f
        val midY = with(density) { maxHeight.toPx() } / 2f
        val animX by animateFloatAsState(
            targetValue = (gyroX * 1500f).coerceIn(
                -midX + 50f,
                midX - 50f
            )
        )
        val animY by animateFloatAsState(
            targetValue = (gyroY * 1500f).coerceIn(
                -midY + 50f,
                                             midY - 50f
            )
        )
        viewmodel.cursor=Offset(midX + animX, midY + animY)
        when (viewmodel.nowpage) {
            "home" -> home(viewmodel)
            "quiz" -> quiz(viewmodel)
            "total" -> total(viewmodel)
            "history"->history(viewmodel)
        }
        Box(
            modifier = Modifier
                .size(20.dp)
                .offset {
                    IntOffset(
                        (midX + animX - 10.dp.toPx()).roundToInt(),
                        (midY + animY - 10.dp.toPx()).roundToInt()
                    )
                }
                .background(Color.Red, CircleShape)
        ) {}
        Box(
            Modifier
                .fillMaxSize()
                .padding(20.dp), contentAlignment = Alignment.BottomEnd
        ) {
            IconButton(onClick = { gyroX = 0f; gyroY = 0f }) {
                Icon(
                    Icons.Default.Refresh,
                    null,
                    modifier = Modifier.size(32.dp)
                )
            }
        }
    }
}