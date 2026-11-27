package com.example.writeworld.data.repository

import com.example.writeworld.data.model.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class FakeWorkRepository : WorkRepository {

    private val _works = MutableStateFlow(
        listOf(
            Work(
                id = "work_1",
                title = "Забытый мир",
                author = "Чокопай",
                description = "История путешествия по забытому королевству.",
                genre = "Фэнтези",
                type = WorkType.BOOK,
                format = WorkFormat.EXTENDED,
                chapters = listOf(
                    Chapter(
                        id = "chapter_1",
                        number = 1,
                        title = "Пробуждение",
                        content = "Герой открыл глаза. Перед ним простиралось незнакомое королевство, скрытое густым туманом."
                    ),
                    Chapter(
                        id = "chapter_2",
                        number = 2,
                        title = "Незнакомец",
                        content = "На дороге появился странник. Он знал гораздо больше, чем хотел рассказать."
                    )
                )
            ),

            Work(
                id = "work_2",
                title = "Тёмный лес",
                author = "Алекс",
                description = "Таинственный лес скрывает древнюю тайну.",
                genre = "Фэнтези",
                type = WorkType.STORY,
                format = WorkFormat.STANDARD,
                chapters = listOf(
                    Chapter(
                        id = "chapter_3",
                        number = 1,
                        title = "Начало пути",
                        content = "Лес встретил путешественника необычной тишиной. Ни одна птица не нарушала спокойствие."
                    )
                )
            ),

            Work(
                id = "work_3",
                title = "За гранью",
                author = "Орион",
                description = "Путешествие за пределы известной Вселенной.",
                genre = "Фантастика",
                type = WorkType.BOOK,
                format = WorkFormat.EXTENDED,
                chapters = listOf(
                    Chapter(
                        id = "chapter_4",
                        number = 1,
                        title = "Сигнал",
                        content = "Космическая станция получила неизвестный сигнал из далёкой галактики."
                    )
                )
            ),

            Work(
                id = "work_4",
                title = "Лунный свет",
                author = "Луна",
                description = "История случайной встречи под ночным небом.",
                genre = "Романтика",
                type = WorkType.STORY,
                format = WorkFormat.STANDARD,
                chapters = listOf(
                    Chapter(
                        id = "chapter_5",
                        number = 1,
                        title = "Встреча",
                        content = "Ночной город постепенно затихал, когда двое незнакомцев встретились на старом мосту."
                    )
                )
            )
        )
    )

    override val works = _works.asStateFlow()

    // Библиотека изначально пустая
    private val _library =
        MutableStateFlow<Map<String, ReadingStatus>>(
            emptyMap()
        )

    override val library = _library.asStateFlow()

    // Черновики изначально отсутствуют
    private val _drafts =
        MutableStateFlow<List<Work>>(emptyList())

    override val drafts = _drafts.asStateFlow()

    override fun findWork(id: String): Work? {
        return _works.value.firstOrNull {
            it.id == id
        } ?: _drafts.value.firstOrNull {
            it.id == id
        }
    }

    override fun addToLibrary(workId: String) {

        if (_works.value.none { it.id == workId }) {
            return
        }

        _library.update { current ->
            if (workId in current) {
                current
            } else {
                current + (workId to ReadingStatus.PLANNED)
            }
        }
    }

    override fun removeFromLibrary(workId: String) {
        _library.update { current ->
            current - workId
        }
    }

    override fun setReadingStatus(
        workId: String,
        status: ReadingStatus
    ) {
        _library.update { current ->
            if (workId in current) {
                current + (workId to status)
            } else {
                current
            }
        }
    }

    override fun saveDraft(work: Work) {
        _drafts.update { current ->

            val existing = current.any {
                it.id == work.id
            }

            if (existing) {
                current.map {
                    if (it.id == work.id) work else it
                }
            } else {
                current + work
            }
        }
    }

    override fun deleteDraft(workId: String) {
        _drafts.update { current ->
            current.filterNot {
                it.id == workId
            }
        }
    }
}
