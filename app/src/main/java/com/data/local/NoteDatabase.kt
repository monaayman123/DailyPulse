package com.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Database(entities = [NoteEntity::class], version = 2)
abstract class NoteDataBase : RoomDatabase() {
    abstract fun noteDao(): NoteDao

    @Module
    @InstallIn(SingletonComponent::class)
    object DatabaseModule {

        @Singleton
        @Provides
        fun provideDatabase(@ApplicationContext context: Context): NoteDataBase {
            return Room.databaseBuilder(
                context,
                NoteDataBase::class.java,
                "MyNoteDatabase"
            ).fallbackToDestructiveMigration()
                .build()
        }

        @Provides
        fun provideNoteDao(db: NoteDataBase): NoteDao = db.noteDao()
    }

}