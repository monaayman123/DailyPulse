package com.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notes")
data class NoteEntity (
    @PrimaryKey(autoGenerate = true) val id: Int,
    val title: String,
    val timestamp: Long,
    val imagePath: String?,
    val audioPath: String?,
    val videoPath: String?
)