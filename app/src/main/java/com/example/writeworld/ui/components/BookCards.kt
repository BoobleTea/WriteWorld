package com.example.writeworld.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.writeworld.ui.theme.*
import com.example.writeworld.data.model.Work
import com.example.writeworld.data.model.WorkFormat

@Composable
fun ContinueReadingCard(
    work: Work,
    chapterIndex: Int,
    hasStarted: Boolean,
    onRead: () -> Unit
) {
    val totalChapters = work.chapters.size

    val progress = if (hasStarted && totalChapters > 0) {
        ((chapterIndex + 1).toFloat() / totalChapters)
            .coerceIn(0f, 1f)
    } else {
        0f
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                CardColor,
                RoundedCornerShape(18.dp)
            )
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .width(85.dp)
                    .height(125.dp)
                    .background(
                        CoverColor,
                        RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (
                        work.format == WorkFormat.EXTENDED
                    ) "✦" else "📖",
                    fontSize = 36.sp,
                    color = AccentLightColor
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = work.title,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextColor
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = work.author,
                    color = SecondaryTextColor,
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = if (hasStarted) {
                        "Глава ${chapterIndex + 1} из $totalChapters"
                    } else {
                        "Глав: $totalChapters"
                    },
                    color = AccentLightColor,
                    fontSize = 13.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(7.dp)
                        .background(
                            ProgressTrackColor,
                            RoundedCornerShape(50)
                        )
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(progress)
                            .fillMaxHeight()
                            .background(
                                AccentColor,
                                RoundedCornerShape(50)
                            )
                    )
                }

                if (hasStarted) {
                    Spacer(modifier = Modifier.height(5.dp))

                    Text(
                        text = "Последняя открытая глава",
                        color = SecondaryTextColor,
                        fontSize = 11.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onRead,
            enabled = totalChapters > 0,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = if (hasStarted) {
                    "Продолжить чтение"
                } else {
                    "Начать чтение"
                },
                fontWeight = FontWeight.Bold
            )
        }
    }
}


@Composable
fun BookCard(
    title: String,
    genre: String,
    emoji: String,
    coverColor: Color
) {
    Column(
        modifier = Modifier.width(135.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(175.dp)
                .background(
                    coverColor,
                    RoundedCornerShape(14.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = emoji,
                fontSize = 48.sp
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = title,
            color = TextColor,
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = genre,
            color = SecondaryTextColor,
            fontSize = 12.sp
        )
    }
}