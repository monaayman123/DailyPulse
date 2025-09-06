package com.example.audioplayer

import java.io.File

interface AudioPlayerRepository {
    fun playRecording(audioFile: File)
    fun stop()
    fun getAudioFilePath(): String


}