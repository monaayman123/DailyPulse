package com.example.audioplayer

import java.io.File

interface AudioRecorderRepository {
    fun startRecording(outputFile: File)
    fun stopRecording()
}