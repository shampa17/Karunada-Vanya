package com.karunada.vanya.presentation.screens.settings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.karunada.vanya.R
import com.karunada.vanya.presentation.viewmodel.SettingsViewModel

@Composable
fun SettingsScreen(viewModel: SettingsViewModel = hiltViewModel()) {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(text = stringResource(id = R.string.settings_title), style = MaterialTheme.typography.headlineSmall)
        Text(text = stringResource(id = R.string.settings_language), style = MaterialTheme.typography.titleMedium)

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Button(onClick = { viewModel.setLanguage("en") }) {
                Text("English")
            }
            Button(onClick = { viewModel.setLanguage("kn") }) {
                Text("ಕನ್ನಡ")
            }
        }

        Text(text = stringResource(id = R.string.settings_badges), style = MaterialTheme.typography.titleMedium)
        Text(text = "• ${stringResource(id = R.string.badge_first_alert)}")
        Text(text = "• ${stringResource(id = R.string.badge_quiz_star)}")
        Text(text = "• ${stringResource(id = R.string.badge_sound_listener)}")
    }
}
