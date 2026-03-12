package com.example.streamflix.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import com.example.streamflix.presentation.ui.theme.Dimens.fontSize1
import com.example.streamflix.presentation.ui.theme.Dimens.fontSize26
import com.example.streamflix.presentation.ui.theme.Dimens.size12
import com.example.streamflix.presentation.ui.theme.Dimens.size16
import com.example.streamflix.presentation.ui.theme.Dimens.size26
import com.example.streamflix.presentation.ui.theme.Dimens.size6

@Composable
fun TopBar(
    onSearchClick: () -> Unit = {},
    onProfileClick: () -> Unit = {}
) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color.Black.copy(alpha = 0.9f),
                        Color.Transparent
                    )
                )
            )
            .padding(horizontal = size16, vertical = size12)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "StreamFlix",
                color = Color.Red,
                fontSize = fontSize26,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = fontSize1
            )

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                IconButton(onClick = onSearchClick) {

                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search",
                        tint = Color.White,
                        modifier = Modifier.size(size26)
                    )
                }

                Spacer(modifier = Modifier.width(size6))

                IconButton(onClick = onProfileClick) {

                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Profile",
                        tint = Color.White,
                        modifier = Modifier.size(size26)
                    )
                }
            }
        }
    }
}