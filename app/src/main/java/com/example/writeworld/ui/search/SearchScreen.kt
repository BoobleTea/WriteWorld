package com.example.writeworld.ui.search

import androidx.compose.foundation.background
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
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.writeworld.data.model.Work
import com.example.writeworld.data.model.WorkFormat
import com.example.writeworld.ui.theme.*

@Composable
fun SearchScreen(
    onWorkClick: (String) -> Unit,
    searchViewModel: SearchViewModel = viewModel()
) {
    val state by searchViewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Поиск",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = TextColor
        )

        OutlinedTextField(
            value = state.query,
            onValueChange = searchViewModel::updateQuery,
            placeholder = {
                Text("Название, автор или жанр")
            },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            trailingIcon = {
                if (state.query.isNotEmpty()) {
                    TextButton(
                        onClick = {
                            searchViewModel.updateQuery("")
                        }
                    ) {
                        Text("×")
                    }
                }
            }
        )

        // Фильтры произведений
        Row(
            modifier = Modifier.horizontalScroll(
                rememberScrollState()
            ),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = state.format == null,
                onClick = {
                    searchViewModel.selectFormat(null)
                },
                label = { Text("Все") }
            )

            FilterChip(
                selected = state.format == WorkFormat.STANDARD,
                onClick = {
                    searchViewModel.selectFormat(
                        WorkFormat.STANDARD
                    )
                },
                label = { Text("Обычные") }
            )

            FilterChip(
                selected = state.format == WorkFormat.EXTENDED,
                onClick = {
                    searchViewModel.selectFormat(
                        WorkFormat.EXTENDED
                    )
                },
                label = { Text("Расширенные") }
            )
        }

        Text(
            text = "Найдено: ${state.results.size}",
            color = SecondaryTextColor,
            fontSize = 14.sp
        )

        if (state.results.isEmpty()) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment =
                        Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Ничего не найдено",
                        color = SecondaryTextColor
                    )

                    TextButton(
                        onClick = searchViewModel::clearSearch
                    ) {
                        Text("Сбросить фильтры")
                    }
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement =
                    Arrangement.spacedBy(12.dp)
            ) {
                items(
                    items = state.results,
                    key = { it.id }
                ) { work ->
                    SearchWorkCard(
                        work = work,
                        onClick = {
                            onWorkClick(work.id)
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun SearchWorkCard(
    work: Work,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardColor
        )
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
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
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Text(
                    text = work.title,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextColor
                )

                Text(
                    text = work.author,
                    color = SecondaryTextColor,
                    fontSize = 14.sp
                )

                Text(
                    text = "${work.genre} · ${work.type.title}",
                    color = SecondaryTextColor,
                    fontSize = 12.sp
                )

                Text(
                    text = work.format.title,
                    color = AccentLightColor,
                    fontSize = 12.sp
                )
            }

            Text(
                text = "›",
                color = AccentColor,
                fontSize = 26.sp
            )
        }
    }
}
