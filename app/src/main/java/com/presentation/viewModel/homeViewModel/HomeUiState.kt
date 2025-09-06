package com.presentation.viewModel.homeViewModel

import com.data.local.NoteEntity

data class HomeUiState(
    val notes: List<NoteEntity> = emptyList(),
    val noteTitle: String = "",
    val cityName: String = "",
    val countryCode: String = "",
)
