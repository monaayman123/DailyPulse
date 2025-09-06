package com.data.repo

import com.data.local.NoteDao
import com.data.local.NoteEntity
import com.domain.repository.NoteRepository

class NoteRepositoryImpl (
    private val noteDao: NoteDao
): NoteRepository {
    override suspend fun getAllNotes(): List<NoteEntity> {
       return noteDao.getAllNotes()
    }

    override suspend fun insertNote(note: NoteEntity) {
        noteDao.insertNote(note)
    }

    override suspend fun deleteNote(noteId: Int) {
        noteDao.deleteNoteById(noteId)
    }

    override suspend fun updateNote(note: NoteEntity) {
        noteDao.updateNote(note)
    }
}