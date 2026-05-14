package com.karunada.vanya.presentation.screens.alerts

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.karunada.vanya.R
import com.karunada.vanya.domain.model.AlertAnimalType
import com.karunada.vanya.domain.model.AlertSeverity
import com.karunada.vanya.domain.model.MovementAlert
import com.karunada.vanya.presentation.components.GlassCard
import com.karunada.vanya.presentation.theme.DangerHigh
import com.karunada.vanya.presentation.theme.DangerLow
import com.karunada.vanya.presentation.theme.DangerMid
import com.karunada.vanya.presentation.viewmodel.AlertsViewModel
import com.karunada.vanya.presentation.viewmodel.PostAlertViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun AlertsFeedScreen(
    viewModel: AlertsViewModel = hiltViewModel(),
    onOpenMap: () -> Unit = {},
) {
    val alerts by viewModel.alerts.collectAsStateWithLifecycle()

    LazyColumn(
        modifier = Modifier.padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(bottom = 96.dp, top = 12.dp),
    ) {
        item {
            Button(onClick = onOpenMap, modifier = Modifier.fillMaxWidth()) {
                Text(text = stringResource(id = R.string.alert_map_title))
            }
        }
        if (alerts.isEmpty()) {
            item {
                Text(
                    text = stringResource(id = R.string.alerts_empty),
                    style = MaterialTheme.typography.bodyLarge,
                )
            }
        } else {
            items(alerts, key = { it.id }) { alert ->
                AlertCard(alert = alert)
            }
        }
    }
}

@Composable
private fun AlertCard(alert: MovementAlert) {
    val severityColor = when (alert.severity) {
        AlertSeverity.HIGH -> DangerHigh
        AlertSeverity.MEDIUM -> DangerMid
        AlertSeverity.LOW -> DangerLow
    }
    val dateFormatter = remember { SimpleDateFormat("dd MMM yyyy HH:mm", Locale.getDefault()) }

    GlassCard(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(text = alert.animalType.name, style = MaterialTheme.typography.titleLarge)
                Icon(Icons.Rounded.WarningAmber, contentDescription = null, tint = severityColor)
            }
            Text(text = alert.village, style = MaterialTheme.typography.titleMedium)
            Text(
                text = dateFormatter.format(Date(alert.timestampMillis)),
                style = MaterialTheme.typography.bodySmall,
            )
            Text(text = alert.description, style = MaterialTheme.typography.bodyMedium)
            Text(
                text = stringResource(
                    id = when (alert.severity) {
                        AlertSeverity.HIGH -> R.string.alerts_severity_high
                        AlertSeverity.MEDIUM -> R.string.alerts_severity_medium
                        AlertSeverity.LOW -> R.string.alerts_severity_low
                    },
                ),
                color = severityColor,
                style = MaterialTheme.typography.labelLarge,
            )
            Text(text = "${alert.latitude}, ${alert.longitude}", style = MaterialTheme.typography.bodySmall)
            alert.imageUrl?.let { url ->
                AsyncImage(model = url, contentDescription = null, modifier = Modifier.height(160.dp))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostAlertScreen(navController: NavController, viewModel: PostAlertViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestMultiplePermissions(),
    ) { granted ->
        if (granted.values.any { it }) {
            viewModel.refreshLocation()
        }
    }

    val pickImage = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
    ) { uri ->
        viewModel.updateImage(uri)
    }

    LaunchedEffect(Unit) {
        permissionLauncher.launch(
            arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION,
            ),
        )
    }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(text = stringResource(id = R.string.post_alert_title), style = MaterialTheme.typography.headlineSmall)

        AnimalDropdown(selected = state.animal, onSelect = viewModel::updateAnimal)
        SeverityDropdown(selected = state.severity, onSelect = viewModel::updateSeverity)

        OutlinedTextField(
            value = state.village,
            onValueChange = viewModel::updateVillage,
            modifier = Modifier.fillMaxWidth(),
            label = { Text(stringResource(id = R.string.field_village)) },
        )
        OutlinedTextField(
            value = state.description,
            onValueChange = viewModel::updateDescription,
            modifier = Modifier.fillMaxWidth(),
            label = { Text(stringResource(id = R.string.field_description)) },
        )
        OutlinedTextField(
            value = state.reporter,
            onValueChange = viewModel::updateReporter,
            modifier = Modifier.fillMaxWidth(),
            label = { Text(stringResource(id = R.string.field_reporter)) },
        )

        Button(
            onClick = {
                permissionLauncher.launch(
                    arrayOf(
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION,
                    ),
                )
            },
            modifier = Modifier.fillMaxWidth(),
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(Icons.Rounded.LocationOn, contentDescription = null)
                Text(text = stringResource(id = R.string.action_capture_location))
            }
        }

        Text(
            text = state.latitude?.let { lat ->
                state.longitude?.let { lng -> "GPS: $lat, $lng" }
            } ?: "GPS pending…",
            style = MaterialTheme.typography.bodyMedium,
        )

        Button(
            onClick = {
                pickImage.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
            },
        ) {
            Text(text = stringResource(id = R.string.field_image_optional))
        }

        Button(
            onClick = {
                viewModel.submit { ok ->
                    if (ok) navController.popBackStack()
                }
            },
            enabled = !state.isSending,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(text = stringResource(id = R.string.action_submit))
        }

        state.message?.let {
            Text(text = it, color = MaterialTheme.colorScheme.error)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AnimalDropdown(selected: AlertAnimalType, onSelect: (AlertAnimalType) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it }
    ) {
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(type = MenuAnchorType.PrimaryNotEditable),
            readOnly = true,
            value = selected.name,
            onValueChange = {},
            label = { Text("Animal type") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            AlertAnimalType.entries.forEach { type ->
                DropdownMenuItem(
                    text = { Text(type.name) },
                    onClick = {
                        onSelect(type)
                        expanded = false
                    },
                    contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding,
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SeverityDropdown(selected: AlertSeverity, onSelect: (AlertSeverity) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it }
    ) {
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(type = MenuAnchorType.PrimaryNotEditable),
            readOnly = true,
            value = selected.name,
            onValueChange = {},
            label = { Text("Severity") },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(),
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            AlertSeverity.entries.forEach { type ->
                DropdownMenuItem(
                    text = { Text(type.name) },
                    onClick = {
                        onSelect(type)
                        expanded = false
                    },
                    contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding,
                )
            }
        }
    }
}

@Composable
fun AlertMapScreen(alertsViewModel: AlertsViewModel = hiltViewModel()) {
    val alerts by alertsViewModel.alerts.collectAsStateWithLifecycle()
    val first = alerts.firstOrNull()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(text = stringResource(id = R.string.alert_map_title), style = MaterialTheme.typography.headlineSmall)
        if (first == null) {
            Text(text = stringResource(id = R.string.alerts_empty))
        } else {
            val url =
                "https://staticmap.openstreetmap.de/staticmap.php?center=${first.latitude},${first.longitude}&zoom=11&size=800x500&maptype=mapnik"
            AsyncImage(
                model = url,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
                    .background(Color.Black.copy(alpha = 0.2f)),
            )
            Text(text = "${first.village} • ${first.animalType.name}")
        }
    }
}
