package com.karunada.vanya.presentation.screens.coexist

import android.speech.tts.TextToSpeech
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.karunada.vanya.R
import com.karunada.vanya.data.staticdata.CoexistenceCatalog
import com.karunada.vanya.domain.model.CoexistenceGuide
import com.karunada.vanya.presentation.components.GlassCard
import java.util.Locale

@Composable
fun CoexistScreen() {
    val guides = remember { CoexistenceCatalog.guides() }
    var expandedId by remember { mutableStateOf<String?>(null) }

    val context = LocalContext.current
    val tts = remember(context) {
        TextToSpeech(context) { /* Init handled silently for brevity */ }
    }

    DisposableEffect(tts) {
        onDispose {
            tts.stop()
            tts.shutdown()
        }
    }

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(16.dp),
    ) {
        items(guides, key = { it.id }) { guide ->
            GuideCard(
                guide = guide,
                expanded = expandedId == guide.id,
                onToggle = {
                    expandedId = if (expandedId == guide.id) null else guide.id
                },
                onReadAloud = {
                    val title = context.getString(guide.titleRes)
                    val body = context.getString(guide.bodyRes)
                    tts.language = Locale.getDefault()
                    @Suppress("DEPRECATION")
                    tts.speak("$title. $body", TextToSpeech.QUEUE_FLUSH, null)
                },
                onStop = { tts.stop() },
            )
        }
    }
}

@Composable
private fun GuideCard(
    guide: CoexistenceGuide,
    expanded: Boolean,
    onToggle: () -> Unit,
    onReadAloud: () -> Unit,
    onStop: () -> Unit,
) {
    GlassCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onToggle() },
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(text = stringResource(id = guide.titleRes), style = MaterialTheme.typography.titleLarge)
            AnimatedVisibility(visible = expanded) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(text = stringResource(id = guide.bodyRes), style = MaterialTheme.typography.bodyMedium)
                    Button(onClick = onReadAloud) {
                        Text(text = stringResource(id = R.string.coexist_read_aloud))
                    }
                    Button(onClick = onStop) {
                        Text(text = stringResource(id = R.string.coexist_stop))
                    }
                }
            }
        }
    }
}
