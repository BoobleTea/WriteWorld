package com.example.writeworld.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.writeworld.ui.theme.AccentColor
import com.example.writeworld.ui.theme.BackgroundColor
import com.example.writeworld.ui.theme.CardColor
import com.example.writeworld.ui.theme.SecondaryTextColor

@Composable
fun WriteWorldBottomBar(
    selectedTab: Int,
    onTabSelected: (Int) -> Unit
) {
    val items = Screen.entries.map { it.icon to it.title }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(CardColor)
            .navigationBarsPadding()
            .padding(top = 8.dp, bottom = 6.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        items.forEachIndexed { index, item ->

            val isSelected = selectedTab == index
            val isCreate = Screen.entries[index] == Screen.CREATE

            val iconColor = when {
                isCreate -> BackgroundColor
                isSelected -> AccentColor
                else -> SecondaryTextColor
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .clickable {
                        onTabSelected(index)
                    }
                    .padding(vertical = 5.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .background(
                            color = when {
                                isCreate -> AccentColor
                                isSelected -> AccentColor.copy(
                                    alpha = 0.15f
                                )
                                else -> Color.Transparent
                            },
                            shape = RoundedCornerShape(12.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = item.first,
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold,
                        color = iconColor
                    )
                }

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = item.second,
                    fontSize = 9.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = if (isSelected) {
                        AccentColor
                    } else {
                        SecondaryTextColor
                    }
                )
            }
        }
    }
}