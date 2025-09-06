package com.presentation.screen.AddNewNote.composable

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dailypulse.R
import com.presentation.screen.AddNewNote.utils.AudioController
import kotlinx.coroutines.delay
import java.io.File

@Composable
fun AddNewAudioNote(
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val audioController = remember { AudioController(context) }

    var audioFile by remember { mutableStateOf<File?>(null) }
    var isRecording by remember { mutableStateOf(false) }
    var isPlaying by remember { mutableStateOf(false) }
    var durationText by remember { mutableStateOf("00:00") }
    var sliderPosition by remember { mutableStateOf(0f) }
    var maxPosition by remember { mutableStateOf(1f) }
    val animatedSlider by animateFloatAsState(targetValue = sliderPosition)


    LaunchedEffect(isPlaying) {
        if (isPlaying) {
            while (audioController.isPlaying()) {
                sliderPosition = audioController.currentPosition()
                delay(100)
            }
            sliderPosition = 0f
            isPlaying = false
        }
    }

    Column(
        modifier = modifier
            .padding(bottom = 16.dp)
            .fillMaxWidth()
            ,
    ) {
        Text(text = "Audio", fontSize = 20.sp, color = Color.White)
        Spacer(modifier = Modifier.height(12.dp))


        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.DarkGray, RoundedCornerShape(16.dp))
                .padding(12.dp)
                .clickable {
                    if (!isRecording) {
                        audioFile = audioController.startRecording()
                        isRecording = true
                    } else {
                        audioController.stopRecording()
                        isRecording = false
                        durationText = audioController.getAudioDuration(audioFile)
                        maxPosition = audioController.getMaxDuration(audioFile)
                    }
                },
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                painter = painterResource(
                    id = if (isRecording) R.drawable.mic__play else R.drawable.mic
                ),
                contentDescription = "Recording",
                tint = Color.White,
                modifier = Modifier.size(24.dp)
            )
            Text(
                text = if (isRecording) "Recording..." else "Start Recording",
                color = Color.White,
                modifier = Modifier.padding(start = 16.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))


        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .background(Color.DarkGray, RoundedCornerShape(16.dp))
                    .padding(12.dp)
                    .clickable(enabled = audioFile != null) {
                        if (audioFile == null) return@clickable
                        if (!isPlaying) {
                            audioController.playRecording(audioFile) {
                                isPlaying = false
                                sliderPosition = 0f
                            }
                            isPlaying = true
                        } else {
                            audioController.stopPlayback()
                            isPlaying = false
                        }
                    }
            ) {
                Icon(
                    painter = painterResource(
                        id = if (isPlaying) R.drawable.pause_button else R.drawable.play
                    ),
                    contentDescription = "Play",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))


            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(4.dp)
                    .background(Color.DarkGray, RoundedCornerShape(16.dp))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(fraction = animatedSlider / maxPosition)
                        .fillMaxHeight()
                        .background(Color(0xFF1976D2), RoundedCornerShape(16.dp))
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = durationText,
                fontSize = 12.sp,
                color = Color.White
            )
        }
    }
}
