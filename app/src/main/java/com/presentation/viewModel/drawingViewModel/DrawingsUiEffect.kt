package com.presentation.viewModel.drawingViewModel

import android.graphics.Bitmap

sealed interface DrawingsUiEffect {
    data class NavigateToAddNewNoteScreen(val noteImagePath: String): DrawingsUiEffect
    data class SaveImage(val bitmap: Bitmap) : DrawingsUiEffect
    data class ShowToast(val message: String) : DrawingsUiEffect
    data object NavigateToHomeScreen : DrawingsUiEffect
}