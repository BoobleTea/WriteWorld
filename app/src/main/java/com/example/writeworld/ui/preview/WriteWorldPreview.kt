package com.example.writeworld.ui.preview

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.writeworld.navigation.WriteWorldScaffold
import com.example.writeworld.ui.home.HomeScreen
import com.example.writeworld.ui.theme.BackgroundColor
import com.example.writeworld.ui.theme.WriteWorldTheme
import androidx.compose.runtime.remember
import com.example.writeworld.data.repository.FakeWorkRepository

@Preview(
    name = "Маленький телефон",
    widthDp = 320,
    heightDp = 700,
    showBackground = true,
    showSystemUi = false
)
@Preview(
    name = "Средний телефон",
    widthDp = 360,
    heightDp = 800,
    showBackground = true,
    showSystemUi = false
)
@Preview(
    name = "Большой телефон",
    widthDp = 412,
    heightDp = 915,
    showBackground = true,
    showSystemUi = false
)
@Preview(
    name = "Крупный шрифт",
    widthDp = 360,
    heightDp = 800,
    fontScale = 1.3f,
    showBackground = true,
    showSystemUi = false
)


@Composable
fun WriteWorldAdaptivePreview() {

    val previewWorks = remember {
        FakeWorkRepository().works.value
    }

    WriteWorldTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundColor)
        ) {

            WriteWorldScaffold(
                selectedTab = 0,
                onTabSelected = {}
            ) {

                HomeScreen(
                    works = previewWorks,
                    lastReadWorkId = "work_1",
                    lastReadChapter = 0,
                    onSearch = {},
                    onWorkClick = {},
                    onContinueReading = { _, _ -> }
                )
            }
        }
    }
}


