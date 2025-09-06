package com.presentation.viewModel.homeViewModel

interface HomeInteractionListener {
    data class OnNoteClick(val noteId: Int) : HomeInteractionListener
    data object OnFloatingActionButtonClick : HomeInteractionListener
}