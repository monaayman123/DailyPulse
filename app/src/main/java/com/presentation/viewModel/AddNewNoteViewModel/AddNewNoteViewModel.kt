package com.presentation.viewModel.AddNewNoteViewModel

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.data.local.NoteEntity
import com.domain.useCase.AddNoteUseCase
import com.example.audioplayer.AudioPlayerRepository
import com.presentation.navigation.Route
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddNewNoteViewModel @Inject constructor(
    private val addNoteUseCase: AddNoteUseCase,
    private val audioPlayerRepository: AudioPlayerRepository,
    private val savedStateHandle: SavedStateHandle,
) : ViewModel() {
    private val _state = MutableStateFlow(AddNewNoteUiState())
    val state = _state.asStateFlow()
    private val _effect = MutableSharedFlow<AddNewNoteUiEffect>()
    val effect = _effect.asSharedFlow()

    fun onEvent(event: AddNewNoteInteractionListener) {
        when (event) {
            AddNewNoteInteractionListener.OnSaveClick -> {
                saveNote()
            }

            is AddNewNoteInteractionListener.OnTitleChange -> {
                _state.update { it.copy(noteTitle = event.title) }
            }

            AddNewNoteInteractionListener.OnAudioChange -> {
                val audioPath = audioPlayerRepository.getAudioFilePath()
                _state.update { it.copy(noteAudio = audioPath) }
            }

            AddNewNoteInteractionListener.OnDrawingClick -> {
                viewModelScope.launch {
                    _effect.emit(AddNewNoteUiEffect.NavigateToDrawing)
                }
            }

            AddNewNoteInteractionListener.OnImageChange -> {}
            AddNewNoteInteractionListener.OnRecordVideoChange -> {}

        }
    }

    private fun saveNote() {
        val imagePath = savedStateHandle.toRoute<Route.AddNewImageNote>().noteImagePath
        Log.d("TAG", "saveNote: $imagePath")
        viewModelScope.launch {
            val currentState = _state.value
            val currentAudioPath = audioPlayerRepository.getAudioFilePath()
            if (currentState.noteTitle.isNotBlank()) {
                addNoteUseCase(
                    NoteEntity(
                        id = 0,
                        title = currentState.noteTitle,
                        timestamp = System.currentTimeMillis(),
                        imagePath = imagePath,
                        audioPath = currentAudioPath,
                        videoPath = ""
                    )
                )
                _effect.emit(AddNewNoteUiEffect.ShowToast("Note saved successfully"))
            } else {
                _effect.emit(AddNewNoteUiEffect.ShowToast("Title can't be empty"))
            }
        }
    }
}
