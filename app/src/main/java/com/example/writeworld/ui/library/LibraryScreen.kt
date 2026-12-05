package com.example.writeworld.ui.library

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.writeworld.data.model.ReadingStatus
import com.example.writeworld.data.model.WorkFormat
import com.example.writeworld.ui.theme.*

@Composable
fun LibraryScreen(
    libraryViewModel: LibraryViewModel,
    onWorkClick: (String) -> Unit,
    onEditDraft: (String) -> Unit
) {

    val showDrafts by
    libraryViewModel.showDrafts.collectAsState()

    val drafts by
    libraryViewModel.drafts.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
    ) {

        Text(
            text = "Моя библиотека",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = TextColor,
            modifier = Modifier.padding(
                start = 20.dp,
                end = 20.dp,
                top = 20.dp
            )
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 20.dp,
                    vertical = 12.dp
                ),
            horizontalArrangement =
                Arrangement.spacedBy(8.dp)
        ) {

            FilterChip(
                selected = !showDrafts,
                onClick = {
                    libraryViewModel.selectDrafts(false)
                },
                label = {
                    Text("Сохранённые")
                },
                modifier = Modifier.weight(1f)
            )

            FilterChip(
                selected = showDrafts,
                onClick = {
                    libraryViewModel.selectDrafts(true)
                },
                label = {
                    Text("Мои произведения")
                },
                modifier = Modifier.weight(1f)
            )
        }

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {

            if (showDrafts) {

                DraftsScreen(
                    drafts = drafts,
                    onEdit = onEditDraft,
                    onDelete = libraryViewModel::deleteDraft
                )

            } else {

                SavedWorksScreen(
                    libraryViewModel = libraryViewModel,
                    onWorkClick = onWorkClick
                )
            }
        }
    }
}


@Composable
private fun SavedWorksScreen(
    libraryViewModel: LibraryViewModel,
    onWorkClick: (String) -> Unit
) {
    val state by libraryViewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {


        Text(
            text = "Твои сохранённые произведения",
            color = SecondaryTextColor,
            fontSize = 15.sp
        )

        // Фильтры по статусу
        Row(
            modifier = Modifier.horizontalScroll(
                rememberScrollState()
            ),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            FilterChip(
                selected = state.selectedStatus == null,
                onClick = {
                    libraryViewModel.selectStatus(null)
                },
                label = { Text("Все") }
            )

            ReadingStatus.entries.forEach { status ->

                FilterChip(
                    selected = state.selectedStatus == status,
                    onClick = {
                        libraryViewModel.selectStatus(status)
                    },
                    label = {
                        Text(status.title)
                    }
                )
            }
        }

        Text(
            text = "Произведений: ${state.entries.size} из ${state.totalCount}",
            color = SecondaryTextColor,
            fontSize = 14.sp
        )

        // Пустая библиотека
        if (state.entries.isEmpty()) {

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment =
                        Alignment.CenterHorizontally,
                    verticalArrangement =
                        Arrangement.spacedBy(12.dp)
                ) {

                    Text(
                        text = "▤",
                        fontSize = 48.sp,
                        color = AccentColor
                    )

                    Text(
                        text = if (state.totalCount == 0) {
                            "Библиотека пока пуста"
                        } else {
                            "Нет произведений с таким статусом"
                        },
                        fontSize = 17.sp,
                        color = TextColor
                    )

                    if (state.totalCount == 0) {
                        Text(
                            text = "Добавь произведение через поиск",
                            color = SecondaryTextColor,
                            fontSize = 14.sp
                        )
                    } else {
                        TextButton(
                            onClick = {
                                libraryViewModel.selectStatus(null)
                            }
                        ) {
                            Text("Показать все")
                        }
                    }
                }
            }

        } else {

            // Список сохранённых произведений
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement =
                    Arrangement.spacedBy(12.dp)
            ) {

                items(
                    items = state.entries,
                    key = { it.work.id }
                ) { entry ->

                    LibraryWorkCard(
                        entry = entry,

                        onClick = {
                            onWorkClick(entry.work.id)
                        },

                        onStatusChanged = { status ->
                            libraryViewModel.setReadingStatus(
                                entry.work.id,
                                status
                            )
                        },

                        onRemove = {
                            libraryViewModel.removeFromLibrary(
                                entry.work.id
                            )
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun LibraryWorkCard(
    entry: LibraryEntry,
    onClick: () -> Unit,
    onStatusChanged: (ReadingStatus) -> Unit,
    onRemove: () -> Unit
) {

    val work = entry.work

    var statusExpanded by remember {
        mutableStateOf(false)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardColor
        )
    ) {

        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            // Информация о произведении
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onClick),
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .width(65.dp)
                        .height(90.dp)
                        .background(
                            CoverColor,
                            RoundedCornerShape(10.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = if (
                            work.format == WorkFormat.EXTENDED
                        ) "✦" else "📖",
                        fontSize = 28.sp,
                        color = AccentLightColor
                    )
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement =
                        Arrangement.spacedBy(5.dp)
                ) {

                    Text(
                        text = work.title,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextColor
                    )

                    Text(
                        text = work.author,
                        fontSize = 14.sp,
                        color = SecondaryTextColor
                    )

                    Text(
                        text = "${work.genre} · ${work.type.title}",
                        fontSize = 12.sp,
                        color = SecondaryTextColor
                    )

                    Text(
                        text = work.format.title,
                        fontSize = 12.sp,
                        color = AccentLightColor
                    )
                }

                Text(
                    text = "›",
                    fontSize = 26.sp,
                    color = AccentColor
                )
            }

            HorizontalDivider(
                color = ProgressTrackColor
            )

            // Управление произведением
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement =
                    Arrangement.spacedBy(8.dp)
            ) {

                Box(
                    modifier = Modifier.weight(1f)
                ) {

                    OutlinedButton(
                        onClick = {
                            statusExpanded = true
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Text(
                            text = "${entry.status.title}  ▾"
                        )
                    }

                    DropdownMenu(
                        expanded = statusExpanded,
                        onDismissRequest = {
                            statusExpanded = false
                        }
                    ) {

                        ReadingStatus.entries.forEach { status ->

                            DropdownMenuItem(
                                text = {
                                    Text(status.title)
                                },
                                onClick = {
                                    statusExpanded = false
                                    onStatusChanged(status)
                                }
                            )
                        }
                    }
                }

                TextButton(
                    onClick = onRemove
                ) {
                    Text(
                        text = "Удалить",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}
