package com.example.writeworld.data.repository

import com.example.writeworld.data.model.ReadingStatus
import com.example.writeworld.data.model.Work
import kotlinx.coroutines.flow.StateFlow

interface WorkRepository {

    // Каталог доступных произведений
    val works: StateFlow<List<Work>>

    // Библиотека пользователя: ID произведения и статус
    val library: StateFlow<Map<String, ReadingStatus>>

    // Черновики пользователя
    val drafts: StateFlow<List<Work>>

    // Получение произведения по ID
    fun findWork(id: String): Work?

    // Добавление в библиотеку
    fun addToLibrary(workId: String)

    // Удаление из библиотеки
    fun removeFromLibrary(workId: String)

    // Изменение статуса чтения
    fun setReadingStatus(
        workId: String,
        status: ReadingStatus
    )

    // Сохранение черновика
    fun saveDraft(work: Work)

    // Удаление черновика
    fun deleteDraft(workId: String)
}
