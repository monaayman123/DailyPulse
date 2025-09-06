package com.di

import android.content.Context
import androidx.lifecycle.SavedStateHandle
import com.data.local.NoteDao
import com.data.repo.LocationRepositoryImpl
import com.data.repo.NoteRepositoryImpl
import com.domain.repository.LocationRepository
import com.domain.repository.NoteRepository
import com.example.audioplayer.AudioPlayerRepository
import com.example.audioplayer.AudioPlayerRepositoryImpl
import com.example.audioplayer.AudioRecorderRepository
import com.example.audioplayer.AudioRecorderRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.qualifiers.ApplicationContext
import io.ktor.client.HttpClient
import kotlinx.serialization.json.Json

@Module
@InstallIn(ViewModelComponent::class)
class RepoModule {
    @Provides
    fun provideNoteRepository(noteDao: NoteDao): NoteRepository {
        return NoteRepositoryImpl(noteDao)
    }

    @Provides
    fun provideLocationRepository(): LocationRepository {
        return LocationRepositoryImpl(
            client = HttpClient(),
            json = Json { ignoreUnknownKeys = true }
        )
    }

    @Provides
    fun provideAudioPlayerRepository(@ApplicationContext context: Context): AudioPlayerRepository {
        return AudioPlayerRepositoryImpl(context)
    }

    @Provides
    fun provideAudioRecorderRepository(@ApplicationContext context: Context): AudioRecorderRepository {
        return AudioRecorderRepositoryImpl(context)
    }




}