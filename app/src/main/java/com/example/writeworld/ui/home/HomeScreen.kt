package com.example.writeworld.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.writeworld.data.model.Work
import com.example.writeworld.ui.components.BookCard
import com.example.writeworld.ui.components.ContinueReadingCard
import com.example.writeworld.ui.theme.*

@Composable
fun HomeScreen(
    works: List<Work>,
    lastReadWorkId: String?,
    lastReadChapter: Int,
    onSearch: (String) -> Unit,
    onWorkClick: (String) -> Unit,
    onContinueReading: (String, Int) -> Unit
) {
    var searchText by rememberSaveable {
        mutableStateOf("")
    }

    val focusManager = LocalFocusManager.current

    val lastReadWork = works.firstOrNull {
        it.id == lastReadWorkId &&
                it.chapters.isNotEmpty()
    }

    val currentWork = lastReadWork
        ?: works.firstOrNull {
            it.chapters.isNotEmpty()
        }

    fun submitSearch() {
        focusManager.clearFocus()
        onSearch(searchText.trim())
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "WriteWorld",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = TextColor
            )

            Text(
                text = "W",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = AccentColor,
                modifier = Modifier
                    .background(
                        AvatarColor,
                        RoundedCornerShape(50)
                    )
                    .padding(horizontal = 15.dp, vertical = 10.dp)
            )
        }

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "Добро пожаловать!",
            fontSize = 23.sp,
            fontWeight = FontWeight.SemiBold,
            color = TextColor
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Открой для себя новые истории",
            fontSize = 15.sp,
            color = SecondaryTextColor
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Рабочий поиск
        OutlinedTextField(
            value = searchText,
            onValueChange = { searchText = it },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            placeholder = {
                Text(
                    text = "Название, автор или жанр",
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            },
            trailingIcon = {
                TextButton(
                    onClick = { submitSearch() }
                ) {
                    Text("Найти")
                }
            },
            keyboardOptions = KeyboardOptions(
                imeAction = ImeAction.Search
            ),
            keyboardActions = KeyboardActions(
                onSearch = { submitSearch() }
            )
        )

        Spacer(modifier = Modifier.height(30.dp))

        if (currentWork != null) {

            val chapterIndex = if (lastReadWork != null) {
                lastReadChapter.coerceIn(
                    0,
                    currentWork.chapters.lastIndex
                )
            } else {
                0
            }

            Text(
                text = if (lastReadWork != null) {
                    "Продолжить чтение"
                } else {
                    "Начни читать"
                },
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold,
                color = TextColor
            )

            Spacer(modifier = Modifier.height(16.dp))

            ContinueReadingCard(
                work = currentWork,
                chapterIndex = chapterIndex,
                hasStarted = lastReadWork != null,
                onRead = {
                    onContinueReading(
                        currentWork.id,
                        chapterIndex
                    )
                }
            )

            Spacer(modifier = Modifier.height(30.dp))
        }

        PopularBooksSection(
            works = works,
            onWorkClick = onWorkClick
        )
    }
}

@Composable
private fun PopularBooksSection(
    works: List<Work>,
    onWorkClick: (String) -> Unit
) {
    Column {

        Text(
            text = "Популярные произведения",
            color = TextColor,
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            works.forEach { work ->

                val emoji = when (work.genre) {
                    "Фэнтези" -> "🌲"
                    "Фантастика" -> "🌌"
                    "Романтика" -> "🌙"
                    "Детектив" -> "🔍"
                    else -> "📖"
                }

                val coverColor = when (work.genre) {
                    "Фэнтези" -> Color(0xFF1E4A52)
                    "Фантастика" -> Color(0xFF255B66)
                    "Романтика" -> Color(0xFF2D6B73)
                    else -> CoverColor
                }

                Box(
                    modifier = Modifier.clickable {
                        onWorkClick(work.id)
                    }
                ) {
                    BookCard(
                        title = work.title,
                        genre = work.genre,
                        emoji = emoji,
                        coverColor = coverColor
                    )
                }
            }
        }
    }
}
