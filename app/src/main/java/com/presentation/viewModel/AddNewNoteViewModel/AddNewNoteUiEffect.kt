package com.presentation.viewModel.AddNewNoteViewModel

sealed interface AddNewNoteUiEffect {
    data class ShowToast(val message: String) : AddNewNoteUiEffect
    data object NavigateBack : AddNewNoteUiEffect
    data object NavigateToDrawing : AddNewNoteUiEffect
    data object NavigateToImage : AddNewNoteUiEffect
}