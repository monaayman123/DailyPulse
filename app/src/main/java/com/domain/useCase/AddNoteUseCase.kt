package com.domain.useCase

import com.data.local.NoteEntity
import com.domain.repository.NoteRepository
import javax.inject.Inject

class AddNoteUseCase @Inject constructor(
    private val noteRepository: NoteRepository
) {
    suspend operator fun invoke(note: NoteEntity) {
        noteRepository.insertNote(note)
    }
}