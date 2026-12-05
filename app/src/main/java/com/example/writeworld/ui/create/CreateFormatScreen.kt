package com.example.writeworld.ui.create

import androidx.compose.foundation.background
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
import com.example.writeworld.data.model.WorkFormat
import com.example.writeworld.ui.theme.*

@Composable
fun CreateFormatScreen(
    onSelectFormat: (WorkFormat) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Создать произведение",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = TextColor
        )

        Text(
            text = "Выбери формат будущего произведения",
            color = SecondaryTextColor,
            fontSize = 15.sp
        )

        FormatCard(
            icon = "📖",
            title = "Обычное произведение",
            description = "Классическое текстовое произведение с описанием и главами.",
            onClick = {
                onSelectFormat(WorkFormat.STANDARD)
            }
        )

        FormatCard(
            icon = "✦",
            title = "Расширенное произведение",
            description = "Формат WriteWorld. В дальнейшем — карточки персонажей, история мира и дополнительные материалы.",
            onClick = {
                onSelectFormat(WorkFormat.EXTENDED)
            }
        )
    }
}

@Composable
private fun FormatCard(
    icon: String,
    title: String,
    description: String,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardColor
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .background(
                        CoverColor,
                        RoundedCornerShape(14.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = icon,
                    color = AccentLightColor,
                    fontSize = 30.sp
                )
            }

            Text(
                text = title,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold,
                color = TextColor
            )

            Text(
                text = description,
                color = SecondaryTextColor,
                fontSize = 15.sp,
                lineHeight = 22.sp
            )

            Text(
                text = "Выбрать →",
                color = AccentLightColor,
                fontWeight = FontWeight.Medium
            )
        }
    }
}
