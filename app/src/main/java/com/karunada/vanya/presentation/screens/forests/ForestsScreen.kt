package com.karunada.vanya.presentation.screens.forests

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.karunada.vanya.R
import com.karunada.vanya.data.staticdata.ForestProvider
import com.karunada.vanya.presentation.components.GlassCard

@Composable
fun ForestsScreen() {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(16.dp),
    ) {
        item {
            Text(
                text = stringResource(id = R.string.forests_title),
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(bottom = 8.dp),
            )
        }
        items(ForestProvider.reserves, key = { it.id }) { reserve ->
            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(text = reserve.name, style = MaterialTheme.typography.titleLarge)
                    AsyncImage(
                        model = reserve.imageUrl,
                        contentDescription = reserve.name,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp),
                        contentScale = ContentScale.Crop,
                    )
                    Text(text = reserve.biodiversity, style = MaterialTheme.typography.bodyMedium)
                    Text(text = reserve.bestTime, style = MaterialTheme.typography.bodyMedium)
                    Text(text = reserve.protectedSpecies, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}
