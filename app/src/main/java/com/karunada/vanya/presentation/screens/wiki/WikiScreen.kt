package com.karunada.vanya.presentation.screens.wiki

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.karunada.vanya.R
import com.karunada.vanya.domain.model.WildlifeCategory
import com.karunada.vanya.domain.model.WildlifeSpecies
import com.karunada.vanya.presentation.components.GlassCard
import com.karunada.vanya.presentation.viewmodel.WikiViewModel

@Composable
fun WikiScreen(viewModel: WikiViewModel = hiltViewModel()) {
    val species by viewModel.species.collectAsStateWithLifecycle()
    val query by viewModel.query.collectAsStateWithLifecycle()
    val category by viewModel.category.collectAsStateWithLifecycle()

    var expandedId by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
    ) {
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = query,
            onValueChange = viewModel::onQueryChange,
            modifier = Modifier.fillMaxWidth(),
            label = { Text(text = stringResource(id = R.string.wiki_search_hint)) },
            singleLine = true,
        )
        Spacer(modifier = Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(
                selected = category == null,
                onClick = { viewModel.onCategorySelected(null) },
                label = { Text(stringResource(id = R.string.wiki_filter_all)) },
            )
            FilterChip(
                selected = category == WildlifeCategory.MAMMAL,
                onClick = { viewModel.onCategorySelected(WildlifeCategory.MAMMAL) },
                label = { Text(stringResource(id = R.string.wiki_filter_mammal)) },
            )
            FilterChip(
                selected = category == WildlifeCategory.REPTILE,
                onClick = { viewModel.onCategorySelected(WildlifeCategory.REPTILE) },
                label = { Text(stringResource(id = R.string.wiki_filter_reptile)) },
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilterChip(
                selected = category == WildlifeCategory.BIRD,
                onClick = { viewModel.onCategorySelected(WildlifeCategory.BIRD) },
                label = { Text(stringResource(id = R.string.wiki_filter_bird)) },
            )
            FilterChip(
                selected = category == WildlifeCategory.FLORA,
                onClick = { viewModel.onCategorySelected(WildlifeCategory.FLORA) },
                label = { Text(stringResource(id = R.string.wiki_filter_flora)) },
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 96.dp),
        ) {
            items(species, key = { it.id }) { item ->
                SpeciesCard(
                    species = item,
                    expanded = expandedId == item.id,
                    onToggle = {
                        expandedId = if (expandedId == item.id) null else item.id
                    },
                )
            }
        }
    }
}

@Composable
private fun SpeciesCard(
    species: WildlifeSpecies,
    expanded: Boolean,
    onToggle: () -> Unit,
) {
    GlassCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onToggle() },
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            AsyncImage(
                model = species.imageUrl,
                contentDescription = species.englishName,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp),
                contentScale = ContentScale.Crop,
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(text = species.kannadaName, style = MaterialTheme.typography.titleLarge)
            Text(text = species.englishName, style = MaterialTheme.typography.titleMedium)
            Text(text = species.scientificName, style = MaterialTheme.typography.bodySmall)
            AnimatedVisibility(visible = expanded) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = species.habitat, style = MaterialTheme.typography.bodyLarge)
                    Text(
                        text = stringResource(id = R.string.wiki_ecology),
                        style = MaterialTheme.typography.titleSmall,
                    )
                    Text(text = species.ecologicalImportance)
                    Text(
                        text = stringResource(id = R.string.wiki_fun_facts),
                        style = MaterialTheme.typography.titleSmall,
                    )
                    species.funFacts.forEach { fact ->
                        Text(text = "• $fact", style = MaterialTheme.typography.bodyMedium)
                    }
                    Text(
                        text = species.conservationStatus,
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
            }
        }
    }
}
