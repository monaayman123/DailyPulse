package com.presentation.screen.AddNewNote

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.rememberAsyncImagePainter
import com.example.dailypulse.R
import com.presentation.LocalNavController
import com.presentation.navigation.Route
import com.presentation.screen.AddNewNote.composable.AddNewAudioNote
import com.presentation.viewModel.AddNewNoteViewModel.AddNewNoteInteractionListener
import com.presentation.viewModel.AddNewNoteViewModel.AddNewNoteUiEffect
import com.presentation.viewModel.AddNewNoteViewModel.AddNewNoteUiState
import com.presentation.viewModel.AddNewNoteViewModel.AddNewNoteViewModel

@Composable
fun AddNewNoteScreen(
    viewModel: AddNewNoteViewModel = hiltViewModel()
) {
    val state = viewModel.state.collectAsState()
   val context = LocalContext.current
    val navController = LocalNavController.current
    LaunchedEffect(key1 = true){
        viewModel.effect.collect{effect->
            when(effect){
                is AddNewNoteUiEffect.NavigateBack -> {
                    navController.popBackStack()
                }
                is AddNewNoteUiEffect.NavigateToDrawing -> {
                    navController.navigate(Route.DrawingNote)
                }
                is AddNewNoteUiEffect.NavigateToImage -> {
                }
                is AddNewNoteUiEffect.ShowToast -> {
                    if (effect.message.isNotBlank()) {
                        Toast.makeText(context, effect.message, Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    AddNewNoteContent(
        state = state.value,
        onEvent = viewModel::onEvent
    )
}

@Composable
private fun AddNewNoteContent(
    state: AddNewNoteUiState,
    onEvent: (AddNewNoteInteractionListener) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF121212))
            .padding(16.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = "New Note",
                fontSize = 24.sp,
                color = Color.White,
                modifier = Modifier
                    .padding(bottom = 16.dp)

            )
            AddTextNote(
                state = state,
                onEvent = onEvent
            )
            AddImageNote()
            AddAudioNote()
            AddDrawingNote(
                onClick = { onEvent(AddNewNoteInteractionListener.OnDrawingClick) },
                state = state
            )
        }
        SaveButton(
            onClick = { onEvent(AddNewNoteInteractionListener.OnSaveClick) },
            modifier = Modifier
                .padding(bottom = 16.dp)
                .align(Alignment.BottomCenter)
        )

    }
}

@Composable
private fun SaveButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(shape = RoundedCornerShape(8.dp), color = Color(0xFF1976D2))
            .clickable(
                onClick = onClick
            )
            .padding(12.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Save Note",
            fontSize = 16.sp,
            color = Color.White,
        )
    }
}

@Composable
private fun AddDrawingNote(
    state: AddNewNoteUiState,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Text(
            text = "Drawing",
            fontSize = 16.sp,
            color = Color.White,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = Color(0xFF1E1E1E),
                    shape = RoundedCornerShape(8.dp)
                )
                .clickable(
                    onClick = onClick
                )
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                modifier = Modifier
                    .padding(end = 16.dp)
                    .size(24.dp),
                painter = painterResource(id = R.drawable.drawing_brush_black_icon),
                contentDescription = null,
                tint = Color.White
            )
            Text(
                text = "Add Drawing",
                fontSize = 16.sp,
                color = Color.White,
            )

        }
        Spacer(modifier = Modifier.height(16.dp))
        AddImageNote(
            noteImagePath = state.noteDrawing
        )

    }
}

@Composable
private fun AddAudioNote(
) {
    AddNewAudioNote()
}

@Composable
private fun AddImageNote() {
    Column(
        modifier = Modifier
            .padding(bottom = 16.dp)
            .fillMaxWidth()
    ) {
        Text(
            text = "Photos",
            fontSize = 16.sp,
            color = Color.White,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.Top
        ) {
            Image(
                painter = painterResource(id = R.drawable.image),
                contentDescription = null,
                modifier = Modifier
                    .padding(end = 12.dp)
                    .size(120.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(shape = RoundedCornerShape(8.dp), color = Color(0xFF1E1E1E)),
                contentScale = ContentScale.Crop
            )

            Box(
                modifier = Modifier
                    .background(
                        color = Color(0xFF1E1E1E),
                        shape = RoundedCornerShape(8.dp)
                    )
                    .padding(16.dp)
            ) {
                Icon(
                    modifier = Modifier.size(24.dp),
                    painter = painterResource(id = R.drawable.camera_black_icon),
                    contentDescription = null,
                    tint = Color.White

                )
            }

        }
    }
}

@Composable
private fun AddTextNote(
    state: AddNewNoteUiState, onEvent: (AddNewNoteInteractionListener) -> Unit
) {
    TextField(
        value = state.noteTitle,
        onValueChange = { newText ->
            onEvent(AddNewNoteInteractionListener.OnTitleChange(newText))
        },
        modifier = Modifier
            .padding(bottom = 16.dp)
            .fillMaxWidth()
            .height(120.dp),
        placeholder = {
            Text(
                text = "Write Something...",
                fontSize = 16.sp,
                color = Color.Gray,
            )
        },
        textStyle = LocalTextStyle.current.copy(color = Color.White),
        shape = RoundedCornerShape(8.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color(0xFF1E1E1E),
            unfocusedContainerColor = Color(0xFF1E1E1E),
            disabledContainerColor = Color(0xFF1E1E1E),
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent,
            cursorColor = Color.Gray,
        )
    )
}@Composable
private fun AddImageNote(noteImagePath: String) {
    if (noteImagePath.isNotBlank()) {
        Image(
            painter = rememberAsyncImagePainter(noteImagePath),
            contentDescription = null,
            modifier = Modifier
                .size(120.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0xFF1E1E1E)),
            contentScale = ContentScale.Crop
        )
    }
}
