package com.presentation.viewModel.AddNewNoteViewModel

interface AddNewNoteInteractionListener {
    data object OnSaveClick : AddNewNoteInteractionListener
    data class OnTitleChange(val title: String) : AddNewNoteInteractionListener
    data object OnAudioChange : AddNewNoteInteractionListener
    data object OnDrawingChange : AddNewNoteInteractionListener
    data object OnImageChange : AddNewNoteInteractionListener
    data object OnRecordVideoChange : AddNewNoteInteractionListener
    data object OnDrawingClick : AddNewNoteInteractionListener


}