package com.presentation.viewModel.AddNewNoteViewModel

import kotlinx.datetime.LocalDate

data class AddNewNoteUiState(
    val noteTitle: String = "",
    val noteDate: LocalDate = LocalDate(2025, 9, 5),
    val noteIcon: Int = 0,
    val noteAudio: String = "",
    val noteDrawing: String = "",
    val noteImage: String = "",
    val noteRecordVideo: String = "",
    val noteTitleError: String = ""
)
