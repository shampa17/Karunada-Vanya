package com.karunada.vanya.presentation

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.karunada.vanya.KarunadaApplication
import com.karunada.vanya.presentation.navigation.KarunadaNavHost
import com.karunada.vanya.presentation.theme.KarunadaTheme
import com.karunada.vanya.presentation.viewmodel.MainViewModel
import dagger.hilt.android.AndroidEntryPoint
import androidx.appcompat.app.AppCompatActivity

/**
 * Single-activity host for Compose navigation, edge-to-edge drawing, and locale bridging.
 */
@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KarunadaTheme {
                LocaleBridge()
                KarunadaNavHost()
            }
        }
    }
}

@Composable
private fun LocaleBridge(mainViewModel: MainViewModel = hiltViewModel()) {
    val tag by mainViewModel.languageTag.collectAsStateWithLifecycle()
    val context = LocalContext.current
    LaunchedEffect(tag) {
        (context.applicationContext as KarunadaApplication).applyLocale(tag)
    }
}
