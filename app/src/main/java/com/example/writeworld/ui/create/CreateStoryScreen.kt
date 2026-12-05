package com.example.writeworld.ui.create

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.writeworld.data.model.WorkType
import com.example.writeworld.ui.theme.*

@Composable
fun CreateStoryScreen(
    storyViewModel: CreateStoryViewModel,
    onBack: () -> Unit,
    onNext: (String) -> Unit
) {
    val state = storyViewModel.uiState

    var genreExpanded by remember {
        mutableStateOf(false)
    }

    val genres = listOf(
        "Фэнтези",
        "Фантастика",
        "Романтика",
        "Детектив",
        "Приключения",
        "Драма",
        "Ужасы",
        "Другое"
    )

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
            text = "Новое произведение",
            fontSize = 27.sp,
            fontWeight = FontWeight.Bold,
            color = TextColor
        )

        Text(
            text = "Формат: ${state.selectedFormat.title}",
            color = AccentLightColor,
            fontSize = 15.sp
        )

        Text(
            text = "Название",
            fontSize = 17.sp,
            fontWeight = FontWeight.SemiBold
        )

        OutlinedTextField(
            value = state.title,
            onValueChange = storyViewModel::updateTitle,
            placeholder = {
                Text("Название произведения")
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(14.dp)
        )

        Text(
            text = "Тип произведения",
            fontSize = 17.sp,
            fontWeight = FontWeight.SemiBold
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            WorkType.entries.chunked(2).forEach { types ->

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement =
                        Arrangement.spacedBy(12.dp)
                ) {
                    types.forEach { type ->

                        FilterChip(
                            selected = state.selectedType == type,
                            onClick = {
                                storyViewModel.selectType(type)
                            },
                            label = {
                                Text(type.title)
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp)
                        )
                    }
                }
            }
        }

        Text(
            text = "Жанр",
            fontSize = 17.sp,
            fontWeight = FontWeight.SemiBold
        )

        Box {
            OutlinedButton(
                onClick = {
                    genreExpanded = true
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp)
            ) {
                Text("${state.selectedGenre}  ▾")
            }

            DropdownMenu(
                expanded = genreExpanded,
                onDismissRequest = {
                    genreExpanded = false
                }
            ) {
                genres.forEach { genre ->

                    DropdownMenuItem(
                        text = { Text(genre) },
                        onClick = {
                            storyViewModel.selectGenre(genre)
                            genreExpanded = false
                        }
                    )
                }
            }
        }

        Text(
            text = "Описание",
            fontSize = 17.sp,
            fontWeight = FontWeight.SemiBold
        )

        OutlinedTextField(
            value = state.description,
            onValueChange =
                storyViewModel::updateDescription,
            placeholder = {
                Text("О чём будет ваше произведение?")
            },
            modifier = Modifier.fillMaxWidth(),
            minLines = 4,
            maxLines = 6,
            shape = RoundedCornerShape(14.dp)
        )

        Button(
            onClick = {
                val workId = storyViewModel.prepareDraft()

                if (workId != null) {
                    onNext(workId)
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 54.dp),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                text = "Перейти к редактору",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        if (state.resultMessage.isNotEmpty()) {
            Text(
                text = state.resultMessage,
                color = MaterialTheme.colorScheme.error,
                fontSize = 14.sp
            )
        }
    }
}
