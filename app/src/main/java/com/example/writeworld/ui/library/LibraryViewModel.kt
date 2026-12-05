package com.example.writeworld.ui.library

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.writeworld.data.AppContainer
import com.example.writeworld.data.model.ReadingStatus
import com.example.writeworld.data.model.Work
import kotlinx.coroutines.flow.*

// Одно произведение в библиотеке
data class LibraryEntry(
    val work: Work,
    val status: ReadingStatus
)

// Состояние экрана библиотеки
data class LibraryUiState(
    val entries: List<LibraryEntry> = emptyList(),
    val selectedStatus: ReadingStatus? = null,
    val totalCount: Int = 0
)

class LibraryViewModel : ViewModel() {

    private val repository = AppContainer.workRepository

    private val selectedStatus =
        MutableStateFlow<ReadingStatus?>(null)

    val library = repository.library

    val drafts = repository.drafts

    private val _showDrafts = MutableStateFlow(false)

    val showDrafts = _showDrafts.asStateFlow()

    fun selectDrafts(show: Boolean) {
        _showDrafts.value = show
    }

    fun deleteDraft(workId: String) {
        repository.deleteDraft(workId)
    }


    val uiState: StateFlow<LibraryUiState> = combine(
        repository.works,
        repository.library,
        selectedStatus
    ) { works, library, statusFilter ->

        val allEntries = works.mapNotNull { work ->
            library[work.id]?.let { status ->
                LibraryEntry(
                    work = work,
                    status = status
                )
            }
        }

        val filteredEntries = allEntries.filter {
            statusFilter == null ||
                    it.status == statusFilter
        }

        LibraryUiState(
            entries = filteredEntries,
            selectedStatus = statusFilter,
            totalCount = allEntries.size
        )

    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = LibraryUiState()
    )

    fun selectStatus(status: ReadingStatus?) {
        selectedStatus.value = status
    }

    fun addToLibrary(workId: String) {
        repository.addToLibrary(workId)
    }

    fun removeFromLibrary(workId: String) {
        repository.removeFromLibrary(workId)
    }

    fun toggleLibrary(workId: String) {
        if (workId in repository.library.value) {
            removeFromLibrary(workId)
        } else {
            addToLibrary(workId)
        }
    }

    fun setReadingStatus(
        workId: String,
        status: ReadingStatus
    ) {
        repository.setReadingStatus(workId, status)
    }
}
