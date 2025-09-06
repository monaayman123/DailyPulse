package com.presentation.screen.AddNewNote.utils

import android.content.Context
import android.media.MediaPlayer
import android.media.MediaRecorder
import java.io.File

class AudioController(private val context: Context) {

    private var recorder: MediaRecorder? = null
    private var player: MediaPlayer? = null

    fun startRecording(): File {
        val file = File.createTempFile("audio_note_", ".mp4", context.cacheDir)
        recorder = MediaRecorder().apply {
            setAudioSource(MediaRecorder.AudioSource.MIC)
            setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
            setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
            setOutputFile(file.absolutePath)
            prepare()
            start()
        }
        return file
    }

    fun stopRecording() {
        recorder?.apply {
            stop()
            reset()
            release()
        }
        recorder = null
    }

    fun playRecording(file: File?, onComplete: () -> Unit) {
        if (file == null || !file.exists()) return

        player?.release()
        player = MediaPlayer().apply {
            setDataSource(file.absolutePath)
            prepare()
            start()
            setOnCompletionListener { onComplete() }
        }
    }

    fun stopPlayback() {
        player?.stop()
        player?.release()
        player = null
    }

    fun isPlaying(): Boolean = player?.isPlaying ?: false
    fun currentPosition(): Float = player?.currentPosition?.toFloat() ?: 0f

    fun getAudioDuration(file: File?): String {
        if (file == null || !file.exists()) return "00:00"
        val mp = MediaPlayer().apply { setDataSource(file.absolutePath); prepare() }
        val durationMillis = mp.duration
        mp.release()
        val minutes = (durationMillis / 1000) / 60
        val seconds = (durationMillis / 1000) % 60
        return String.format("%02d:%02d", minutes, seconds)
    }

    fun getMaxDuration(file: File?): Float {
        if (file == null || !file.exists()) return 1f
        val mp = MediaPlayer().apply { setDataSource(file.absolutePath); prepare() }
        val durationMillis = mp.duration.toFloat()
        mp.release()
        return durationMillis
    }

}


