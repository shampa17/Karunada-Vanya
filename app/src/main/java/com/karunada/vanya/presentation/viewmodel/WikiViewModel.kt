package com.karunada.vanya.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.karunada.vanya.domain.model.WildlifeCategory
import com.karunada.vanya.domain.model.WildlifeSpecies
import com.karunada.vanya.domain.repository.WildlifeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WikiViewModel @Inject constructor(
    private val wildlifeRepository: WildlifeRepository,
) : ViewModel() {

    private val _query = MutableStateFlow("")
    private val _category = MutableStateFlow<WildlifeCategory?>(null)

    val query: StateFlow<String> = _query.asStateFlow()
    val category: StateFlow<WildlifeCategory?> = _category.asStateFlow()

    val species: StateFlow<List<WildlifeSpecies>> =
        combine(_query, _category) { q, c -> q to c }
            .flatMapLatest { (q, c) -> wildlifeRepository.observeSpecies(q, c) }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    init {
        viewModelScope.launch {
            wildlifeRepository.ensureSeeded()
        }
    }

    fun onQueryChange(value: String) {
        _query.value = value
    }

    fun onCategorySelected(category: WildlifeCategory?) {
        _category.value = category
    }
}
