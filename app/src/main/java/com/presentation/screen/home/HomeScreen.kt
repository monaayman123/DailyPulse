package com.presentation.screen.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.data.local.NoteEntity
import com.example.dailypulse.R
import com.presentation.LocalNavController
import com.presentation.navigation.Route
import com.presentation.viewModel.homeViewModel.HomeInteractionListener
import com.presentation.viewModel.homeViewModel.HomeUiEffect
import com.presentation.viewModel.homeViewModel.HomeUiState
import com.presentation.viewModel.homeViewModel.HomeViewModel

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel()
) {
    val homeUiState = viewModel.state.collectAsStateWithLifecycle()
    val navController = LocalNavController.current
    LaunchedEffect(key1 = true) {
        viewModel.effect.collect { effect ->
            when (effect) {
                HomeUiEffect.NavigateToAddNewNote -> {
                    navController.navigate(Route.AddNewNote)
                }

                is HomeUiEffect.NavigateToNoteDetails -> {
                    navController.navigate(Route.NoteDetails)
                }
            }
        }
    }
    HomeContent(
        modifier = Modifier.fillMaxSize(),
        state = homeUiState.value,
        onEvent = viewModel::onEvent
    )
}

@Composable
private fun HomeContent(
    state: HomeUiState,
    onEvent: (HomeInteractionListener) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF121212))
    ) {
        Column(
            modifier = modifier
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                modifier = Modifier.padding(top = 16.dp),
                text = "My Dairy", color = Color.White, fontSize = 20.sp
            )
            Row(
                modifier = Modifier
                    .padding(vertical = 16.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    modifier = Modifier
                        .padding(end = 12.dp)
                        .size(24.dp),
                    painter = painterResource(id = R.drawable.location_icon),
                    contentDescription = null,
                    tint = Color(0xFF323232)
                )
                Text(
                    text = "${state.cityName}, ${state.countryCode}",
                    color = Color(0xFF323232),
                    fontSize = 14.sp
                )
            }
            val timeInMillis = System.currentTimeMillis()
            val formatted = formatDate(timeInMillis)
            Text(
                modifier = Modifier.padding(bottom = 16.dp),
                text = "Today, ${formatted}",
                color = Color.White,
                fontSize = 20.sp
            )
            var showEmpty by remember { mutableStateOf(false) }

            LaunchedEffect(state.notes) {
                showEmpty = state.notes.isEmpty()
            }

            if (showEmpty) {
                NoItemContainer(Modifier.weight(1f))
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    contentPadding = PaddingValues(16.dp)
                ) {
                    items(state.notes.size) { index ->
                        NoteItem(
                            onNoteClicked = {
                                onEvent(HomeInteractionListener.OnNoteClick(state.notes[index].id))
                            },
                            note = state.notes[index]
                        )
                    }
                }
            }
        }
        Box(
            modifier = Modifier
                .padding(16.dp)
                .size(56.dp)
                .background(shape = RoundedCornerShape(8.dp), color = Color(0xFF1976D2))
                .align(Alignment.BottomEnd)
                .padding(8.dp)
                .clickable(
                    onClick = { onEvent(HomeInteractionListener.OnFloatingActionButtonClick) }
                ),
        ) {
            Icon(
                modifier = Modifier
                    .size(16.dp)
                    .align(Alignment.Center),
                painter = painterResource(id = R.drawable.plus_line_icon),
                contentDescription = null
            )
        }

    }

}

@Composable
private fun NoteItem(
    note: NoteEntity,
    onNoteClicked: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .background(
                shape = RoundedCornerShape(16.dp),
                color = Color(0xFF1E1E1E)
            )
            .clickable(
                onClick = onNoteClicked
            )
            .padding(12.dp),
        verticalArrangement = Arrangement.Center,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                modifier = Modifier.fillMaxWidth(0.8f),
                text = note.title, color = Color(0xFFEDEDED),
                maxLines = 2, overflow = TextOverflow.Ellipsis
            )
            if (!note.audioPath.isNullOrBlank()) {
                Icon(
                    modifier = Modifier.size(24.dp),
                    painter = painterResource(id = R.drawable.mic),
                    contentDescription = "Audio Note",
                    tint = Color(0xFF9E9E9E)
                )
            }

            if (!note.imagePath.isNullOrBlank()) {
                Icon(
                    modifier = Modifier
                        .padding(start = 8.dp)
                        .size(24.dp),
                    painter = painterResource(id = R.drawable.image_photography_icon),
                    contentDescription = "Image Note",
                    tint = Color(0xFF9E9E9E)
                )
            }
        }
        val noteDate = formatTimestamp(note.timestamp)
        Text(
            modifier = Modifier.weight(1f),
            text = noteDate, color = Color(0xFF9E9E9E),
        )
    }
}

@Composable
private fun NoItemContainer(
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            painter = painterResource(id = R.drawable.file_line_icon),
            contentDescription = null,
            modifier = Modifier.size(64.dp),
            tint = Color.White
        )
        Text(
            modifier = Modifier.padding(top = 16.dp),
            text = "No notes yet!\nTap the + button to create one.",
            color = Color.Gray,
            fontSize = 18.sp,
            textAlign = TextAlign.Center
        )
    }


}