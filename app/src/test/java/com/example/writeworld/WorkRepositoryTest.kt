package com.example.writeworld

import com.example.writeworld.data.model.ReadingStatus
import com.example.writeworld.data.repository.FakeWorkRepository
import org.junit.Assert.*
import org.junit.Test

class WorkRepositoryTest {

    @Test
    fun catalogContainsWorks() {
        val repository = FakeWorkRepository()

        assertEquals(4, repository.works.value.size)
        assertNotNull(repository.findWork("work_1"))
    }

    @Test
    fun libraryWorksCorrectly() {
        val repository = FakeWorkRepository()

        repository.addToLibrary("work_1")
        repository.addToLibrary("work_1")

        assertEquals(1, repository.library.value.size)

        repository.setReadingStatus(
            "work_1",
            ReadingStatus.READING
        )

        assertEquals(
            ReadingStatus.READING,
            repository.library.value["work_1"]
        )

        repository.removeFromLibrary("work_1")

        assertTrue(repository.library.value.isEmpty())
    }

    @Test
    fun draftCanBeSavedAndUpdated() {
        val repository = FakeWorkRepository()

        val draft = repository.works.value.first().copy(
            id = "draft_1",
            title = "Мой черновик"
        )

        repository.saveDraft(draft)

        assertEquals(1, repository.drafts.value.size)

        repository.saveDraft(
            draft.copy(title = "Новое название")
        )

        assertEquals(1, repository.drafts.value.size)

        assertEquals(
            "Новое название",
            repository.drafts.value.first().title
        )

        repository.deleteDraft("draft_1")

        assertTrue(repository.drafts.value.isEmpty())
    }
}
