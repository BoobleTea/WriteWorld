package com.example.writeworld.ui.library

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.writeworld.data.model.Work
import com.example.writeworld.ui.theme.*

@Composable
fun DraftsScreen(
    drafts: List<Work>,
    onEdit: (String) -> Unit,
    onDelete: (String) -> Unit
) {

    var draftToDelete by remember {
        mutableStateOf<Work?>(null)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = "Черновиков: ${drafts.size}",
            fontSize = 14.sp,
            color = SecondaryTextColor
        )

        if (drafts.isEmpty()) {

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
                        text = "✎",
                        fontSize = 48.sp,
                        color = AccentColor
                    )

                    Text(
                        text = "Пока нет произведений",
                        fontSize = 18.sp,
                        color = TextColor
                    )

                    Text(
                        text = "Создай свою первую историю",
                        color = SecondaryTextColor
                    )
                }
            }

        } else {

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement =
                    Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(
                    items = drafts,
                    key = { it.id }
                ) { work ->

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = CardColor
                        )
                    ) {

                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement =
                                Arrangement.spacedBy(10.dp)
                        ) {

                            Text(
                                text = work.title,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = TextColor
                            )

                            Text(
                                text = "${work.type.title} · ${work.genre}",
                                color = SecondaryTextColor,
                                fontSize = 14.sp
                            )

                            Text(
                                text = work.format.title,
                                color = AccentLightColor,
                                fontSize = 13.sp
                            )

                            Text(
                                text = work.description,
                                color = SecondaryTextColor,
                                fontSize = 14.sp
                            )

                            Text(
                                text = "Черновик · Глав: ${work.chapters.size}",
                                color = AccentLightColor,
                                fontSize = 13.sp
                            )

                            HorizontalDivider(
                                color = ProgressTrackColor
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment =
                                    Alignment.CenterVertically,
                                horizontalArrangement =
                                    Arrangement.spacedBy(8.dp)
                            ) {

                                Button(
                                    onClick = {
                                        onEdit(work.id)
                                    },
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text("Редактировать")
                                }

                                TextButton(
                                    onClick = {
                                        draftToDelete = work
                                    }
                                ) {
                                    Text(
                                        text = "Удалить",
                                        color =
                                            MaterialTheme.colorScheme.error
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    draftToDelete?.let { work ->

        AlertDialog(
            onDismissRequest = {
                draftToDelete = null
            },
            title = {
                Text("Удалить черновик?")
            },
            text = {
                Text(
                    "Произведение «${work.title}» будет удалено."
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDelete(work.id)
                        draftToDelete = null
                    }
                ) {
                    Text(
                        text = "Удалить",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        draftToDelete = null
                    }
                ) {
                    Text("Отмена")
                }
            }
        )
    }
}
