
package com.example.writeworld.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.writeworld.ui.components.BookCard
import com.example.writeworld.ui.components.ContinueReadingCard
import com.example.writeworld.ui.theme.AccentColor
import com.example.writeworld.ui.theme.AvatarColor
import com.example.writeworld.ui.theme.BackgroundColor
import com.example.writeworld.ui.theme.CardColor
import com.example.writeworld.ui.theme.SecondaryTextColor
import com.example.writeworld.ui.theme.TextColor

@Composable
fun HomeScreen() {
    var searchText by rememberSaveable { mutableStateOf("") }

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

        BasicTextField(
            value = searchText,
            onValueChange = { searchText = it },
            singleLine = true,
            textStyle = androidx.compose.ui.text.TextStyle(
                color = TextColor,
                fontSize = 16.sp
            ),
            decorationBox = { innerTextField ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            CardColor,
                            RoundedCornerShape(14.dp)
                        )
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "⌕",
                        fontSize = 24.sp,
                        color = AccentColor
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Box(modifier = Modifier.weight(1f)) {
                        if (searchText.isEmpty()) {
                            Text(
                                text = "Название, автор или жанр...",
                                color = SecondaryTextColor,
                                fontSize = 15.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        innerTextField()
                    }
                }
            }
        )

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "Продолжить чтение",
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold,
            color = TextColor
        )

        Spacer(modifier = Modifier.height(16.dp))

        ContinueReadingCard()

        Spacer(modifier = Modifier.height(30.dp))

        PopularBooksSection()
    }
}

@Composable
fun PopularBooksSection() {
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
            BookCard(
                title = "Тёмный лес",
                genre = "Фэнтези",
                emoji = "🌲",
                coverColor = Color(0xFF1E4A52)
            )

            BookCard(
                title = "За гранью",
                genre = "Фантастика",
                emoji = "🌌",
                coverColor = Color(0xFF255B66)
            )

            BookCard(
                title = "Лунный свет",
                genre = "Романтика",
                emoji = "🌸",
                coverColor = Color(0xFF2D6B73)
            )

            BookCard(
                title = "Закулисье",
                genre = "Детектив",
                emoji = "🔍",
                coverColor = Color(0xFF183B42)
            )
        }
    }
}
