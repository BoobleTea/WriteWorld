package com.example.writeworld.ui.editor

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.writeworld.data.model.Work
import com.example.writeworld.data.model.Chapter
import com.example.writeworld.ui.theme.*
import java.util.UUID

@Composable
fun EditorScreen(
    work: Work?,
    onBack: () -> Unit,
    onSave: (Work) -> Unit
) {
    if (work == null) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            TextButton(onClick = onBack) {
                Text("← Назад")
            }

            Text("Черновик не найден")
        }

        return
    }

    val chapter = work.chapters.firstOrNull()

    var chapterTitle by rememberSaveable(work.id) {
        mutableStateOf(chapter?.title ?: "Глава 1")
    }

    var content by rememberSaveable(work.id) {
        mutableStateOf(chapter?.content ?: "")
    }

    var errorMessage by rememberSaveable(work.id) {
        mutableStateOf("")
    }

    val wordCount = content.trim()
        .split(Regex("\\s+"))
        .count { it.isNotBlank() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        TextButton(onClick = onBack) {
            Text("← Назад")
        }

        Text(
            text = "Редактор",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = TextColor
        )

        Text(
            text = work.title,
            fontSize = 20.sp,
            color = AccentLightColor
        )

        Text(
            text = "${work.type.title} · ${work.format.title}",
            color = SecondaryTextColor,
            fontSize = 14.sp
        )

        HorizontalDivider(
            color = ProgressTrackColor
        )

        Text(
            text = "Название главы",
            fontWeight = FontWeight.SemiBold,
            color = TextColor
        )

        OutlinedTextField(
            value = chapterTitle,
            onValueChange = {
                chapterTitle = it
                errorMessage = ""
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(12.dp)
        )

        Text(
            text = "Текст произведения",
            fontWeight = FontWeight.SemiBold,
            color = TextColor
        )

        OutlinedTextField(
            value = content,
            onValueChange = {
                content = it
                errorMessage = ""
            },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("Начни писать свою историю...")
            },
            minLines = 8,
            maxLines = 12,
            shape = RoundedCornerShape(14.dp)
        )

        Text(
            text = "Слов: $wordCount · Символов: ${content.length}",
            color = SecondaryTextColor,
            fontSize = 13.sp
        )

        Button(
            onClick = {
                when {
                    chapterTitle.isBlank() -> {
                        errorMessage =
                            "Введите название главы"
                    }

                    content.isBlank() -> {
                        errorMessage =
                            "Добавьте текст произведения"
                    }

                    else -> {

                        val updatedChapter = Chapter(
                            id = chapter?.id
                                ?: UUID.randomUUID().toString(),
                            number = chapter?.number ?: 1,
                            title = chapterTitle.trim(),
                            content = content
                        )

                        val updatedWork = work.copy(
                            chapters = listOf(updatedChapter) +
                                    work.chapters.drop(1)
                        )

                        onSave(updatedWork)
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 54.dp),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                text = "Сохранить черновик",
                fontWeight = FontWeight.Bold
            )
        }

        if (errorMessage.isNotEmpty()) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}
