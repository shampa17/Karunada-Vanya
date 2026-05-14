package com.karunada.vanya.presentation.viewmodel

import android.content.Context
import android.media.MediaPlayer
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

@HiltViewModel
class SoundsViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
) : ViewModel() {

    private var player: MediaPlayer? = null

    /** Known clips — add matching MP3 files under `res/raw/` (see sounds_readme.txt). */
    val tracks: List<Pair<String, Int>> = listOf(
        "Elephant trumpet" to context.resources.getIdentifier("elephant", "raw", context.packageName),
        "Tiger roar" to context.resources.getIdentifier("tiger", "raw", context.packageName),
        "Peacock call" to context.resources.getIdentifier("peacock", "raw", context.packageName),
        "Hornbill chorus" to context.resources.getIdentifier("hornbill", "raw", context.packageName),
        "Rainforest ambience" to context.resources.getIdentifier("rainforest", "raw", context.packageName),
    )

    fun play(rawResId: Int, onMissing: () -> Unit) {
        stop()
        if (rawResId == 0) {
            onMissing()
            return
        }
        runCatching {
            player = MediaPlayer.create(context, rawResId)?.apply {
                setOnCompletionListener { stop() }
                start()
            }
        }.onFailure {
            onMissing()
        }
        if (player == null) onMissing()
    }

    fun stop() {
        player?.release()
        player = null
    }

    override fun onCleared() {
        stop()
    }
}
