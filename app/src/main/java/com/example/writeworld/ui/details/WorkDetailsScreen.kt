package com.example.writeworld.ui.details

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.writeworld.data.model.Work
import com.example.writeworld.data.model.WorkFormat
import com.example.writeworld.ui.theme.*

@Composable
fun WorkDetailsScreen(
    work: Work?,
    isInLibrary: Boolean,
    onToggleLibrary: () -> Unit,
    onBack: () -> Unit,
    onRead: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        TextButton(onClick = onBack) {
            Text("← Назад")
        }

        if (work == null) {
            Text(
                text = "Произведение не найдено",
                color = TextColor
            )
            return@Column
        }

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .width(105.dp)
                    .height(150.dp)
                    .background(
                        CoverColor,
                        RoundedCornerShape(14.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (
                        work.format == WorkFormat.EXTENDED
                    ) "✦" else "📖",
                    fontSize = 42.sp,
                    color = AccentLightColor
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = work.title,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextColor
                )

                Text(
                    text = "Автор: ${work.author}",
                    color = SecondaryTextColor
                )

                Text(
                    text = "${work.genre} · ${work.type.title}",
                    color = SecondaryTextColor,
                    fontSize = 13.sp
                )

                Text(
                    text = work.format.title,
                    color = AccentLightColor,
                    fontSize = 14.sp
                )
            }
        }

        Button(
            onClick = { onRead(0) },
            enabled = work.chapters.isNotEmpty(),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Начать чтение")
        }

        OutlinedButton(
            onClick = onToggleLibrary,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 50.dp),
            shape = RoundedCornerShape(12.dp)
        ) {

            Text(
                text = if (isInLibrary) {
                    "✓ В библиотеке — убрать"
                } else {
                    "+ Добавить в библиотеку"
                },
                color = if (isInLibrary) {
                    AccentLightColor
                } else {
                    TextColor
                }
            )
        }

        Text(
            text = "Описание",
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold,
            color = TextColor
        )

        Text(
            text = work.description,
            color = SecondaryTextColor,
            fontSize = 16.sp,
            lineHeight = 24.sp
        )

        HorizontalDivider(color = ProgressTrackColor)

        Text(
            text = "Главы (${work.chapters.size})",
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold,
            color = TextColor
        )

        work.chapters.forEachIndexed { index, chapter ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        CardColor,
                        RoundedCornerShape(12.dp)
                    )
                    .clickable {
                        onRead(index)
                    }
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Глава ${chapter.number}. ${chapter.title}",
                    modifier = Modifier.weight(1f),
                    color = TextColor
                )

                Text(
                    text = "›",
                    color = AccentColor,
                    fontSize = 24.sp
                )
            }
        }
    }
}

