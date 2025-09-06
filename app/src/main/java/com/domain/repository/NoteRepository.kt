package com.domain.repository

import com.data.local.NoteEntity

interface NoteRepository {
    suspend fun getAllNotes(): List<NoteEntity>
    suspend fun insertNote(note: NoteEntity)
    suspend fun deleteNote(noteId: Int)
    suspend fun updateNote(note: NoteEntity)

}