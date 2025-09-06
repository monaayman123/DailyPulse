package com.presentation.viewModel.homeViewModel

interface HomeUiEffect {
    data object NavigateToAddNewNote : HomeUiEffect
    data class NavigateToNoteDetails(val noteId: Int) : HomeUiEffect

}