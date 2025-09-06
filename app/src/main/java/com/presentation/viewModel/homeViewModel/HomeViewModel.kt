package com.presentation.viewModel.homeViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.domain.useCase.GetAllNotesUseCase
import com.domain.useCase.location.GetLocationUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getLocationUseCase: GetLocationUseCase,
    private val getAllNotesUseCase: GetAllNotesUseCase

) : ViewModel() {
    private val _state = MutableStateFlow(HomeUiState())
    val state = _state.asStateFlow()
    private val _effect = MutableSharedFlow<HomeUiEffect>()
    val effect = _effect.asSharedFlow()

    init {
        viewModelScope.launch {
            getCurrentLocation()
            getAllNotes()
        }
    }

    fun onEvent(event: HomeInteractionListener) {
        when (event) {
            is HomeInteractionListener.OnFloatingActionButtonClick -> {
                viewModelScope.launch {
                    _effect.emit(HomeUiEffect.NavigateToAddNewNote)
                }
            }

            is HomeInteractionListener.OnNoteClick -> {
                viewModelScope.launch {
                    _effect.emit(HomeUiEffect.NavigateToNoteDetails(event.noteId))
                }
            }
        }
    }

    private suspend fun getAllNotes() {
        _state.update {
            it.copy(
                notes = getAllNotesUseCase()
            )
        }

    }

    private suspend fun getCurrentLocation() {
        _state.update {
            it.copy(
                cityName = getLocationUseCase().city,
                countryCode = getLocationUseCase().countryCode
            )
        }
    }
}