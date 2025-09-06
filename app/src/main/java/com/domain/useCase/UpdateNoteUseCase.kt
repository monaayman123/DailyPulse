package com.domain.useCase

import com.data.local.NoteEntity
import com.domain.repository.NoteRepository
import javax.inject.Inject

class UpdateNoteUseCase @Inject constructor(
    private val noteRepository: NoteRepository
) {
    suspend operator fun invoke(note: NoteEntity) {
        noteRepository.updateNote(note)
    }

}