package com.example.streamflix.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.streamflix.presentation.ui.theme.Dimens.size4
import com.example.streamflix.presentation.ui.theme.Dimens.size8

@Composable
fun DotsIndicator(
    modifier: Modifier = Modifier,
    totalDots: Int,
    selectedIndex: Int
) {

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.Center
    ) {

        repeat(totalDots) { index ->

            val color = if (index == selectedIndex)
                Color.White
            else
                Color.Gray

            Box(
                modifier = Modifier
                    .padding(size4)
                    .size(size8)
                    .background(color, shape = CircleShape)
            )
        }
    }
}