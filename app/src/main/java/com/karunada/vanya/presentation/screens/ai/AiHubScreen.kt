package com.karunada.vanya.presentation.screens.ai

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.karunada.vanya.R
import com.karunada.vanya.presentation.viewmodel.AiViewModel

@Composable
fun AiHubScreen(viewModel: AiViewModel = hiltViewModel()) {
    var tab by remember { mutableStateOf(0) }
    val tabs = listOf(
        stringResource(id = R.string.ai_chat_tab),
        stringResource(id = R.string.ai_safety_tab),
        stringResource(id = R.string.ai_summary_tab),
    )

    val wildlifePrompt by viewModel.wildlifePrompt.collectAsStateWithLifecycle()
    val safetyPrompt by viewModel.safetyPrompt.collectAsStateWithLifecycle()
    val output by viewModel.output.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(text = stringResource(id = R.string.ai_hub_title), style = MaterialTheme.typography.headlineSmall)

        TabRow(selectedTabIndex = tab) {
            tabs.forEachIndexed { idx, title ->
                Tab(selected = tab == idx, onClick = { tab = idx }, text = { Text(title) })
            }
        }

        when (tab) {
            0 -> {
                OutlinedTextField(
                    value = wildlifePrompt,
                    onValueChange = viewModel::updateWildlifePrompt,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text(stringResource(id = R.string.ai_hint_chat)) },
                    minLines = 3,
                )
                Button(onClick = { viewModel.askWildlife() }, modifier = Modifier.fillMaxWidth()) {
                    Text(text = stringResource(id = R.string.ai_action_send))
                }
            }

            1 -> {
                OutlinedTextField(
                    value = safetyPrompt,
                    onValueChange = viewModel::updateSafetyPrompt,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text(stringResource(id = R.string.ai_hint_safety)) },
                    minLines = 3,
                )
                Button(onClick = { viewModel.askSafety() }, modifier = Modifier.fillMaxWidth()) {
                    Text(text = stringResource(id = R.string.ai_action_send))
                }
            }

            else -> {
                Button(onClick = { viewModel.summarizeAlerts() }, modifier = Modifier.fillMaxWidth()) {
                    Text(text = stringResource(id = R.string.ai_action_summarize))
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))
        Text(text = output, style = MaterialTheme.typography.bodyLarge)
    }
}
