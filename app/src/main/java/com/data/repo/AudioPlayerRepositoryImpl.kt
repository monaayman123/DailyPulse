package com.example.audioplayer

import android.content.Context
import android.media.MediaPlayer
import androidx.core.net.toUri
import java.io.File

class AudioPlayerRepositoryImpl(
    private val context: Context
): AudioPlayerRepository {

    private var player: MediaPlayer? = null

    override fun playRecording(file: File) {
        player?.release()
        player = MediaPlayer().apply {
            setDataSource(file.absolutePath)
            prepare()
            start()
        }
    }


    override fun stop() {
        player?.stop()
        player?.release()
        player = null
    }
    fun isPlaying(): Boolean {
        return player?.isPlaying ?: false
    }

    fun currentPosition(): Int {
        return player?.currentPosition ?: 0
    }

    fun setOnCompletionListener(listener: () -> Unit) {
       player?.setOnCompletionListener {
            listener()
        }
    }
    override fun getAudioFilePath(): String {
        val timestamp = System.currentTimeMillis()
        val audioFile = File(context.cacheDir, "audio_note_$timestamp.mp4")
        return audioFile.absolutePath
    }

}
