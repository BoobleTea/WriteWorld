package com.example.writeworld.ui.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.writeworld.data.AppContainer
import com.example.writeworld.data.model.Work
import com.example.writeworld.data.model.WorkFormat
import kotlinx.coroutines.flow.*

data class SearchUiState(
    val query: String = "",
    val format: WorkFormat? = null,
    val results: List<Work> = emptyList()
)

class SearchViewModel : ViewModel() {

    private val repository = AppContainer.workRepository

    private val query = MutableStateFlow("")
    private val format = MutableStateFlow<WorkFormat?>(null)

    val uiState: StateFlow<SearchUiState> = combine(
        repository.works,
        query,
        format
    ) { works, searchQuery, selectedFormat ->

        val results = works.filter { work ->

            val matchesQuery =
                work.title.contains(searchQuery.trim(), ignoreCase = true) ||
                        work.author.contains(searchQuery.trim(), ignoreCase = true) ||
                        work.genre.contains(searchQuery.trim(), ignoreCase = true)

            val matchesFormat =
                selectedFormat == null ||
                        work.format == selectedFormat

            matchesQuery && matchesFormat
        }

        SearchUiState(
            query = searchQuery,
            format = selectedFormat,
            results = results
        )

    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = SearchUiState(
            results = repository.works.value
        )
    )

    fun updateQuery(value: String) {
        query.value = value
    }

    fun selectFormat(value: WorkFormat?) {
        format.value = value
    }

    fun clearSearch() {
        query.value = ""
        format.value = null
    }
}
