package com.presentation.screen

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.platform.LocalContext

@Composable
fun MotionCounterScreen() {
    val context = LocalContext.current
    var counter by rememberSaveable { mutableStateOf(0) }
    var lastUpdateTime by remember { mutableStateOf(0L) }

    val sensorManager = remember {
        context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    }

    val accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

    val sensorListener = remember {
        object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent) {


                val x = event.values[0]
                val threshold = 3f
                val currentTime = System.currentTimeMillis()
                val cooldown = 500L

                if (currentTime - lastUpdateTime < cooldown) return

                if (x > threshold && counter > 0) {
                    counter--
                    lastUpdateTime = currentTime
                } else if (x < -threshold) {
                    counter++
                    lastUpdateTime = currentTime
                }
            }
            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
        }
    }

    DisposableEffect(Unit) {
        sensorManager.registerListener(sensorListener, accelerometer, SensorManager.SENSOR_DELAY_UI)
        onDispose { sensorManager.unregisterListener(sensorListener) }
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Shake Counter", fontSize = 24.sp)
        Spacer(modifier = Modifier.height(24.dp))
        Text(text = "$counter", fontSize = 48.sp)
    }
}
