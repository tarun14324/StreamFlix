package com.example.streamflix.presentation.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp
import com.example.streamflix.presentation.ui.theme.Dimens.size1
import com.example.streamflix.presentation.ui.theme.Dimens.size8
import com.example.streamflix.utils.StreamAsyncImage

@Composable
fun CarouselCard(
    url: String,
    isEnable: Boolean,
    maxScaleX: Float,
    maxScaleY: Float,
    sideWidth: Dp,
    sideHeight: Dp,
    offset: Float,
    labelGap: Dp
) {
    val scaleX = lerp(1f, maxScaleX, 1f - offset)
    val scaleY = lerp(1f, maxScaleY, 1f - offset)
    val alpha = lerp(0.75f, 1f, 1f - offset)

    Column(
        modifier = Modifier, horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            colors = CardDefaults.cardColors(containerColor = Color.Transparent),
            elevation = CardDefaults.cardElevation(defaultElevation = size8),
            border = BorderStroke(
                width = size1,
                color = Color.White,
            ),
            modifier = Modifier
                .width(sideWidth)
                .height(sideHeight)
                .graphicsLayer {
                    this.scaleX = scaleX
                    this.scaleY = scaleY
                    this.alpha = alpha
                }
                .graphicsLayer(alpha = if (isEnable) 1f else 0.5f)

        ) {
            Box(
                Modifier
                    .fillMaxSize()
                    .let { base ->
                        if (isEnable) {
                            base.drawWithCache {
                                val end = Offset(size.width * 0.98f, size.height * 0.99f)
                                val brush = Brush.linearGradient(
                                    colorStops = arrayOf(
                                        0.00f to Color.Black.copy(alpha = 0.40f),
                                        0.74f to Color.White.copy(alpha = 0.08f),
                                        1.00f to Color.Black.copy(alpha = 0.10f),
                                    ),
                                    start = Offset.Zero,
                                    end = end
                                )
                                onDrawWithContent {
                                    drawContent()
                                    drawRect(brush = brush)
                                }
                            }
                        } else base
                    }
            ) {
                StreamAsyncImage(
                    imageUrl = if (isEnable) url else "",
                    withCrossFade = true,
                    modifier = Modifier
                        .fillMaxSize(),
                    contentScale = ContentScale.Crop,
                )

            }
        }
        Spacer(Modifier.height(labelGap))
    }
}

@Preview
@Composable
fun CarouselCardEnablePreview() {
    CarouselCard(
        "",
        true,
        1f,
        1f,
        160.dp,
        224.dp,
        0f,
        24.dp
    )
}

@Preview
@Composable
fun CarouselCardDisablePreview() {
    CarouselCard(
        "",
        false,
        1f,
        1f,
        160.dp,
        224.dp,
        0f,
        24.dp
    )
}