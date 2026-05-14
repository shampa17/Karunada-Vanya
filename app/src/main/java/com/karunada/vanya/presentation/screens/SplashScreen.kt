package com.karunada.vanya.presentation.screens

import android.view.LayoutInflater
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.constraintlayout.motion.widget.MotionLayout
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition
import com.karunada.vanya.R
import kotlinx.coroutines.delay

/**
 * Splash couples MotionLayout-driven silhouette motion with a lightweight Lottie flourish,
 * auto-advancing after three seconds per product brief.
 */
@Composable
fun SplashScreen(onFinished: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize()) {
        AndroidView(
            modifier = Modifier.fillMaxSize(),
            factory = { ctx ->
                LayoutInflater.from(ctx).inflate(R.layout.motion_splash, null, false).apply {
                    val motion = this as MotionLayout
                    motion.post { motion.transitionToEnd() }
                }
            },
        )

        val composition by rememberLottieComposition(
            LottieCompositionSpec.Asset("lottie/karunada_splash.json"),
        )
        val progress by animateLottieCompositionAsState(composition = composition, iterations = 2)

        LottieAnimation(
            composition = composition,
            progress = { progress },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 72.dp)
                .fillMaxWidth()
                .height(160.dp),
        )

        LaunchedEffect(Unit) {
            delay(3000)
            onFinished()
        }
    }
}
