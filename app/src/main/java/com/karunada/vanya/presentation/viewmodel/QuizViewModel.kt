package com.karunada.vanya.presentation.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.karunada.vanya.data.dto.QuizRootDto
import com.karunada.vanya.domain.model.QuizQuestion
import com.squareup.moshi.Moshi
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class QuizViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    moshi: Moshi,
) : ViewModel() {

    private val adapter = moshi.adapter(QuizRootDto::class.java)

    private val _questions = MutableStateFlow<List<QuizQuestion>>(emptyList())
    val questions: StateFlow<List<QuizQuestion>> = _questions.asStateFlow()

    private val _index = MutableStateFlow(0)
    val index: StateFlow<Int> = _index.asStateFlow()

    private val _score = MutableStateFlow(0)
    val score: StateFlow<Int> = _score.asStateFlow()

    init {
        viewModelScope.launch {
            runCatching {
                val json = context.assets.open("quiz.json").bufferedReader().use { it.readText() }
                _questions.value = adapter.fromJson(json)?.questions.orEmpty()
            }
        }
    }

    fun answer(selected: Int) {
        val q = _questions.value.getOrNull(_index.value) ?: return
        if (selected == q.correctIndex) {
            _score.value = _score.value + 1
        }
        _index.value = _index.value + 1
    }

    fun reset() {
        _index.value = 0
        _score.value = 0
    }
}
