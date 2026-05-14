package com.karunada.vanya.presentation.screens.sounds

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.karunada.vanya.presentation.theme.ForestCanopy
import com.karunada.vanya.presentation.theme.ForestDeep
import com.karunada.vanya.presentation.viewmodel.SoundsViewModel

@Composable
fun SoundsScreen(
    viewModel: SoundsViewModel = hiltViewModel()
) {

    var selected by remember { mutableIntStateOf(-1) }
    var showHint by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.padding(horizontal = 16.dp)
    ) {

        Text(
            text = "Nature Sounds",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(
                top = 12.dp,
                bottom = 8.dp
            )
        )

        Text(
            text = "Tap on a sound to play or pause.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(
                top = 12.dp,
                bottom = 96.dp
            )
        ) {

            items(
                items = viewModel.tracks,
                key = { it.second }
            ) { track ->

                val label = track.first
                val rawId = track.second

                SoundRow(
                    label = label,
                    active = selected == rawId,

                    onPlay = {
                        viewModel.play(rawId) {
                            showHint = true
                        }
                        selected = rawId
                    },

                    onPause = {
                        viewModel.stop()
                        selected = -1
                    }
                )
            }
        }

        if (showHint) {

            Text(
                text = "Sound file missing.",
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}

@Composable
private fun SoundRow(
    label: String,
    active: Boolean,
    onPlay: () -> Unit,
    onPause: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        ForestDeep.copy(alpha = 0.85f),
                        ForestCanopy.copy(alpha = 0.65f)
                    )
                ),
                shape = RoundedCornerShape(18.dp)
            )
            .padding(14.dp),

        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                Icon(
                    imageVector = Icons.Rounded.GraphicEq,
                    contentDescription = "Sound",
                    tint = MaterialTheme.colorScheme.onPrimary
                )

                Text(
                    text = label,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }

            IconButton(
                onClick = {
                    if (active) {
                        onPause()
                    } else {
                        onPlay()
                    }
                }
            ) {

                Icon(
                    imageVector = if (active) {
                        Icons.Rounded.Pause
                    } else {
                        Icons.Rounded.PlayArrow
                    },
                    contentDescription = if (active) {
                        "Pause"
                    } else {
                        "Play"
                    },
                    tint = MaterialTheme.colorScheme.onPrimary
                )
            }
        }

        AnimatedWave(active = active)
    }
}

@Composable
private fun AnimatedWave(active: Boolean) {

    val alpha = if (active) 1f else 0.35f

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {

        repeat(12) { index ->

            Box(
                modifier = Modifier
                    .width(18.dp)
                    .height(((index % 4) + 4).dp)
                    .background(
                        color = ForestCanopy.copy(alpha = alpha),
                        shape = RoundedCornerShape(50)
                    )
            )
        }
    }
}