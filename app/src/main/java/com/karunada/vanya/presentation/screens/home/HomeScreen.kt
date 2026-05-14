package com.karunada.vanya.presentation.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Emergency
import androidx.compose.material.icons.rounded.Park
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.People
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.karunada.vanya.R
import com.karunada.vanya.presentation.components.GlassCard
import com.karunada.vanya.presentation.navigation.Routes
import com.karunada.vanya.presentation.theme.ForestDeep
import com.karunada.vanya.presentation.theme.ForestLeaf

data class DashboardDestination(
    val titleId: Int,
    val subtitleId: Int,
    val route: String,
    val icon: ImageVector,
)

@Composable
fun HomeScreen(onOpen: (String) -> Unit) {
    val destinations = listOf(
        DashboardDestination(R.string.dash_wiki_title, R.string.dash_wiki_sub, Routes.WIKI, Icons.Rounded.MenuBook),
        DashboardDestination(R.string.dash_alerts_title, R.string.dash_alerts_sub, Routes.ALERTS, Icons.Rounded.NotificationsActive),
        DashboardDestination(R.string.dash_coexist_title, R.string.dash_coexist_sub, Routes.COEXIST, Icons.Rounded.People),
        DashboardDestination(R.string.dash_sounds_title, R.string.dash_sounds_sub, Routes.SOUNDS, Icons.Rounded.VolumeUp),
        DashboardDestination(R.string.dash_emergency_title, R.string.dash_emergency_sub, Routes.EMERGENCY, Icons.Rounded.Emergency),
        DashboardDestination(R.string.dash_forests_title, R.string.dash_forests_sub, Routes.FORESTS, Icons.Rounded.Park),
        DashboardDestination(R.string.dash_quiz_title, R.string.dash_quiz_sub, Routes.QUIZ, Icons.Rounded.Quiz),
        DashboardDestination(R.string.dash_ai_title, R.string.dash_ai_sub, Routes.AI, Icons.Rounded.AutoAwesome),
        DashboardDestination(R.string.dash_settings_title, R.string.dash_settings_sub, Routes.SETTINGS, Icons.Rounded.Settings),
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(ForestDeep, ForestLeaf.copy(alpha = 0.9f)),
                ),
            ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 18.dp),
        ) {
            Spacer(modifier = Modifier.height(28.dp))
            Text(
                text = stringResource(id = R.string.app_name),
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onPrimary,
            )
            Text(
                text = stringResource(id = R.string.tagline),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f),
            )
            Spacer(modifier = Modifier.height(18.dp))
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                contentPadding = PaddingValues(bottom = 96.dp),
            ) {
                items(destinations, key = { it.route }) { item ->
                    GlassCard(
                        modifier = Modifier
                            .height(150.dp)
                            .clickable { onOpen(item.route) },
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(item.icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Text(
                                text = stringResource(id = item.titleId),
                                style = MaterialTheme.typography.titleMedium,
                            )
                            Text(
                                text = stringResource(id = item.subtitleId),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }
        }

    }
}
