package com.domain.useCase

import com.domain.repository.NoteRepository
import javax.inject.Inject

class DeleteNoteUseCase @Inject constructor(
    private val noteRepository: NoteRepository
) {
    suspend operator fun invoke(noteId: Int) {
        noteRepository.deleteNote(noteId)
    }

}