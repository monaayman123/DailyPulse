package com.domain.useCase

import com.data.local.NoteEntity
import com.domain.repository.NoteRepository
import javax.inject.Inject

class GetAllNotesUseCase @Inject constructor(
    private val noteRepository: NoteRepository
) {
    suspend operator fun invoke(): List<NoteEntity> {
        return noteRepository.getAllNotes()
    }

}