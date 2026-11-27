package com.example.writeworld.data

import com.example.writeworld.data.repository.FakeWorkRepository
import com.example.writeworld.data.repository.WorkRepository

object AppContainer {

    val workRepository: WorkRepository =
        FakeWorkRepository()
}