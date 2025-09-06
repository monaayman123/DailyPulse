package com.presentation.screen.drawingNote

import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.dailypulse.R
import com.presentation.LocalNavController
import com.presentation.navigation.Route
import com.presentation.screen.drawingNote.composable.CanvasControls
import com.presentation.screen.drawingNote.composable.DrawingCanvas
import com.presentation.screen.drawingNote.utils.saveImage
import com.presentation.viewModel.drawingViewModel.DrawingsInteractionListener
import com.presentation.viewModel.drawingViewModel.DrawingsUiEffect
import com.presentation.viewModel.drawingViewModel.DrawingsUiState
import com.presentation.viewModel.drawingViewModel.DrawingsViewModel
import com.presentation.viewModel.drawingViewModel.allColors



@Composable
fun DrawingNoteScreen(
    viewModel: DrawingsViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val navController = LocalNavController.current

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is DrawingsUiEffect.SaveImage -> {
                    try {
                        val timestamp = System.currentTimeMillis()
                        val uri = saveImage(
                            bitmap = effect.bitmap,
                            context = context,
                            imageName = "drawing_$timestamp"
                        )
                        val intent = Intent().apply {
                            action = Intent.ACTION_VIEW
                            setDataAndType(uri, "image/*")
                            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                        }
                        context.startActivity(intent)
                    } catch (e: Exception) {
                    }
                }

                is DrawingsUiEffect.NavigateToAddNewNoteScreen -> {
                    navController.navigate(
                        Route.AddNewImageNote(
                            noteImagePath = effect.noteImagePath
                        )
                    )

                }

                is DrawingsUiEffect.ShowToast -> {
                    Toast.makeText(context, effect.message, Toast.LENGTH_SHORT).show()
                }

                DrawingsUiEffect.NavigateToHomeScreen -> {
                    navController.navigate(Route.Home)
                }
            }
        }
    }
    DrawingNoteContent(
        state = state,
        onAction = viewModel::onAction
    )

}

@Composable
private fun DrawingNoteContent(
    state: DrawingsUiState,
    onAction: (DrawingsInteractionListener) -> Unit,
) {
    val context = LocalContext.current
    var canvasSize by remember { mutableStateOf(IntSize(0, 0)) }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(top = 16.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(R.drawable.cancel),
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.clickable(
                    onClick = {
                        onAction(DrawingsInteractionListener.OnCancelClick)
                    }
                )
            )
            Spacer(modifier = Modifier.weight(1f))
            Text(
                fontSize = 24.sp,
                text = "Drawing",
                color = Color.White
            )

        }
        DrawingCanvas(
            activePaths = state.activePaths,
            finishedPaths = state.finishedPaths,
            onAction = onAction,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .onGloballyPositioned(
                    onGloballyPositioned = { coordinates ->
                        canvasSize = coordinates.size
                    }
                )
        )
        CanvasControls(
            modifier = Modifier
                .padding(top = 12.dp),
            selectedColor = state.selectedColor,
            colors = allColors,
            onSelectColor = {
                onAction(DrawingsInteractionListener.OnSelectColor(it))
            },
            onClearCanvas = {
                onAction(DrawingsInteractionListener.OnClearCanvasClick)
            },
            onUndo = {
                onAction(DrawingsInteractionListener.OnUndoClick)
            },
            onSave = {
                onAction(
                    DrawingsInteractionListener.OnSaveClick(
                        canvasSize.width,
                        canvasSize.height,
                        context = context
                    )
                )
            },
            isCanvasEmpty = state.activePaths.isEmpty() && state.finishedPaths.isEmpty()
        )
    }
}

