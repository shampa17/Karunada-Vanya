package com.karunada.vanya.presentation.screens.quiz

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.karunada.vanya.R
import com.karunada.vanya.presentation.viewmodel.QuizViewModel

@Composable
fun QuizScreen(viewModel: QuizViewModel = hiltViewModel()) {
    val questions by viewModel.questions.collectAsStateWithLifecycle()
    val index by viewModel.index.collectAsStateWithLifecycle()
    val score by viewModel.score.collectAsStateWithLifecycle()

    var selectedOption by remember { mutableStateOf(-1) }

    val question = questions.getOrNull(index)

    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(text = stringResource(id = R.string.quiz_title), style = MaterialTheme.typography.headlineSmall)

        if (questions.isEmpty()) {
            Text(text = stringResource(id = R.string.loading))
            return@Column
        }

        if (question == null) {
            Text(
                text = "Score: $score / ${questions.size}",
                style = MaterialTheme.typography.titleLarge,
            )
            Button(onClick = { viewModel.reset() }) {
                Text(text = stringResource(id = R.string.quiz_finish))
            }
            return@Column
        }

        Text(text = question.question, style = MaterialTheme.typography.titleMedium)

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            question.options.forEachIndexed { idx, option ->
                val selected = selectedOption == idx
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .selectable(selected = selected, onClick = { selectedOption = idx }, role = Role.RadioButton)
                        .padding(vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    RadioButton(selected = selected, onClick = null)
                    Text(text = option, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }

        Button(
            onClick = {
                if (selectedOption >= 0) {
                    viewModel.answer(selectedOption)
                    selectedOption = -1
                }
            },
            enabled = selectedOption >= 0,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(
                text = if (index == questions.lastIndex) {
                    stringResource(id = R.string.quiz_finish)
                } else {
                    stringResource(id = R.string.quiz_next)
                },
            )
        }
    }
}
