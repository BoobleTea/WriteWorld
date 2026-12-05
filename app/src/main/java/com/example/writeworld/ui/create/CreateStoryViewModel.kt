package com.example.writeworld.ui.create

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.writeworld.data.AppContainer
import com.example.writeworld.data.model.*
import java.util.UUID

data class CreateStoryUiState(
    val title: String = "",
    val description: String = "",
    val selectedType: WorkType = WorkType.BOOK,
    val selectedFormat: WorkFormat = WorkFormat.STANDARD,
    val selectedGenre: String = "Не выбран",
    val resultMessage: String = ""
)

class CreateStoryViewModel : ViewModel() {

    private val repository = AppContainer.workRepository

    var uiState by mutableStateOf(CreateStoryUiState())
        private set

    // Произведение, которое ещё не сохранено
    var pendingWork by mutableStateOf<Work?>(null)
        private set

    fun startNewWork(format: WorkFormat) {
        pendingWork = null

        uiState = CreateStoryUiState(
            selectedFormat = format
        )
    }

    fun updateTitle(value: String) {
        uiState = uiState.copy(
            title = value,
            resultMessage = ""
        )
    }

    fun updateDescription(value: String) {
        uiState = uiState.copy(
            description = value,
            resultMessage = ""
        )
    }

    fun selectType(type: WorkType) {
        uiState = uiState.copy(
            selectedType = type,
            resultMessage = ""
        )
    }

    fun selectGenre(genre: String) {
        uiState = uiState.copy(
            selectedGenre = genre,
            resultMessage = ""
        )
    }

    fun validateForm(): String? {
        return when {
            uiState.title.isBlank() ->
                "Введите название произведения"

            uiState.selectedGenre == "Не выбран" ->
                "Выберите жанр"

            uiState.description.isBlank() ->
                "Добавьте описание"

            else -> null
        }
    }

    fun prepareDraft(): String? {

        val error = validateForm()

        if (error != null) {
            uiState = uiState.copy(
                resultMessage = error
            )
            return null
        }

        val id = pendingWork?.id
            ?: "draft_${UUID.randomUUID()}"

        val chapters = pendingWork?.chapters
            ?: listOf(
                Chapter(
                    id = UUID.randomUUID().toString(),
                    number = 1,
                    title = "Глава 1",
                    content = ""
                )
            )

        pendingWork = Work(
            id = id,
            title = uiState.title.trim(),
            author = "Я",
            description = uiState.description.trim(),
            genre = uiState.selectedGenre,
            type = uiState.selectedType,
            format = uiState.selectedFormat,
            chapters = chapters
        )

        return id
    }

    fun saveDraft(work: Work) {
        repository.saveDraft(work)

        if (pendingWork?.id == work.id) {
            pendingWork = null
        }
    }
}
