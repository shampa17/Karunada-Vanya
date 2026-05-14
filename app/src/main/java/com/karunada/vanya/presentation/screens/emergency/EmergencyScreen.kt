package com.karunada.vanya.presentation.screens.emergency

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.karunada.vanya.R
import com.karunada.vanya.data.staticdata.EmergencyProvider
import com.karunada.vanya.presentation.components.GlassCard

@Composable
fun EmergencyScreen() {
    val ctx = LocalContext.current
    var districtQuery by remember { mutableStateOf("") }

    val filtered = remember(districtQuery) {
        val q = districtQuery.trim().lowercase()
        EmergencyProvider.contacts.filter { contact ->
            q.isBlank() ||
                contact.districts.any { it.contains(q) || it == "all" }
        }
    }

    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        Text(
            text = stringResource(id = R.string.emergency_title),
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(top = 12.dp, bottom = 8.dp),
        )
        OutlinedTextField(
            value = districtQuery,
            onValueChange = { districtQuery = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text(text = stringResource(id = R.string.emergency_filter_hint)) },
            singleLine = true,
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 96.dp, top = 12.dp),
        ) {
            items(filtered, key = { it.id }) { contact ->
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(text = contact.title, style = MaterialTheme.typography.titleMedium)
                        Text(text = contact.phone, style = MaterialTheme.typography.bodyLarge)
                        Button(
                            onClick = {
                                val intent = Intent(Intent.ACTION_DIAL).apply {
                                    data = Uri.parse("tel:${contact.phone}")
                                }
                                ctx.startActivity(intent)
                            },
                        ) {
                            Text(text = stringResource(id = R.string.emergency_call))
                        }
                    }
                }
            }
        }
    }
}
