package com.example.writeworld.ui.reader

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.writeworld.data.model.Work
import com.example.writeworld.ui.theme.*

@Composable
fun ReaderScreen(
    work: Work?,
    initialChapter: Int,
    onBack: () -> Unit,
    onChapterChanged: (Int) -> Unit = {}
) {
    if (work == null || work.chapters.isEmpty()) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            TextButton(onClick = onBack) {
                Text("← Назад")
            }

            Text("Текст произведения отсутствует")
        }

        return
    }

    var chapterIndex by rememberSaveable(
        work.id,
        initialChapter
    ) {
        mutableIntStateOf(
            initialChapter.coerceIn(
                0,
                work.chapters.lastIndex
            )
        )
    }

    val chapter = work.chapters[chapterIndex]

    val scrollState = rememberScrollState()

    LaunchedEffect(work.id, chapterIndex) {
        onChapterChanged(chapterIndex)
        scrollState.scrollTo(0)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .padding(20.dp)
    ) {
        TextButton(onClick = onBack) {
            Text("← К произведению")
        }

        Text(
            text = work.title,
            color = SecondaryTextColor,
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Глава ${chapter.number}",
            color = AccentLightColor,
            fontSize = 14.sp
        )

        Text(
            text = chapter.title,
            color = TextColor,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        HorizontalDivider(color = ProgressTrackColor)

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(scrollState)
                .padding(vertical = 20.dp)
        ) {
            Text(
                text = chapter.content,
                color = TextColor,
                fontSize = 19.sp,
                lineHeight = 29.sp
            )
        }

        HorizontalDivider(color = ProgressTrackColor)

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "${chapterIndex + 1} из ${work.chapters.size}",
            modifier = Modifier.align(
                Alignment.CenterHorizontally
            ),
            color = SecondaryTextColor
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = { chapterIndex-- },
                enabled = chapterIndex > 0,
                modifier = Modifier.weight(1f)
            ) {
                Text("← Пред.")
            }

            Button(
                onClick = { chapterIndex++ },
                enabled = chapterIndex < work.chapters.lastIndex,
                modifier = Modifier.weight(1f)
            ) {
                Text("След. →")
            }
        }
    }
}
