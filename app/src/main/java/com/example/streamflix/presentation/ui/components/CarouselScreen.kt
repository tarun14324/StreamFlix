package com.example.streamflix.presentation.ui.components

import android.os.VibrationEffect
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PageSize
import androidx.compose.foundation.pager.PagerDefaults
import androidx.compose.foundation.pager.PagerSnapDistance
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.Dp
import com.example.streamflix.data.model.StreamCarouselData
import com.example.streamflix.presentation.ui.theme.Dimens.size0
import com.example.streamflix.presentation.ui.theme.Dimens.size112
import com.example.streamflix.presentation.ui.theme.Dimens.size156
import com.example.streamflix.presentation.ui.theme.Dimens.size160
import com.example.streamflix.presentation.ui.theme.Dimens.size20
import com.example.streamflix.presentation.ui.theme.Dimens.size224
import com.example.streamflix.presentation.ui.theme.Dimens.size24
import com.example.streamflix.presentation.ui.theme.Dimens.size42
import com.example.streamflix.presentation.ui.theme.Dimens.size50
import kotlin.math.absoluteValue

@Composable
fun CarouselScreen(
    modifier: Modifier = Modifier,
    carouselList: List<StreamCarouselData>,
    onFocusCarousel: (StreamCarouselData) -> Unit,
    isEnable: Boolean = true,
    sideWidth: Dp = size112,
    sideHeight: Dp = size156,
    centerWidth: Dp = size160,
    centerHeight: Dp = size224,
    pageSpacing: Dp = size50,
) {

    if (carouselList.isEmpty()) return

    val maxScaleX = centerWidth / sideWidth
    val maxScaleY = centerHeight / sideHeight

    val labelGap = size24
    val labelHeight = size20
    val pagerTopPadding = if (isEnable) size42 else size20
    val pagerBlockHeight = pagerTopPadding + centerHeight
    val labelSize = if (isEnable) labelGap + labelHeight else size0
    val totalHeight = pagerBlockHeight + labelSize

    val size = carouselList.size

    val startIndex = carouselList.indexOfFirst { it.favorite == true }

    val pagerState = rememberPagerState(initialPage = startIndex, pageCount = { size })
    val currentList by rememberUpdatedState(newValue = carouselList)
    val currentOnFocus by rememberUpdatedState(newValue = onFocusCarousel)

    val vibrator = LocalContext.current.getSystemService(android.os.Vibrator::class.java)
    var lastVibratedPage by remember { mutableIntStateOf(pagerState.currentPage) }

    LaunchedEffect(pagerState, carouselList) {
        snapshotFlow { pagerState.settledPage }
            .collect { index ->
                val item = currentList.getOrNull(index)
                item?.let { currentOnFocus(item) }
            }
    }

    LaunchedEffect(size, startIndex, carouselList) {
        val safeIndex = pagerState.currentPage.coerceIn(0, size - 1)
        if (pagerState.currentPage != safeIndex) {
            lastVibratedPage = safeIndex
            pagerState.scrollToPage(safeIndex)
        } else if (pagerState.currentPage != startIndex) {
            lastVibratedPage = startIndex
            pagerState.scrollToPage(startIndex)
        }
    }

    LaunchedEffect(isEnable) {
        if (!isEnable) {
            pagerState.scrollToPage(0)
        }
    }

    LaunchedEffect(pagerState, isEnable) {
        var hasVibrated = false

        snapshotFlow { pagerState.currentPageOffsetFraction.absoluteValue }
            .collect { fraction ->
                val isCrownAtLowestPoint = fraction < 0.05f
                if (fraction > 0.1f) {
                    hasVibrated = false
                }
                if (isEnable && isCrownAtLowestPoint && !hasVibrated && lastVibratedPage != pagerState.currentPage) {
                    vibrator?.vibrate(VibrationEffect.createOneShot(50L, 200))
                    hasVibrated = true
                    lastVibratedPage = pagerState.currentPage
                }
            }
    }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxWidth()
            .height(totalHeight),
        contentAlignment = Alignment.TopCenter
    ) {
        val containerWidth = maxWidth
        val horizontalPadding = (containerWidth - sideWidth) / 2

        Column(
            Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            HorizontalPager(
                state = pagerState,
                pageSpacing = pageSpacing,
                pageSize = PageSize.Fill,
                userScrollEnabled = isEnable,
                contentPadding = PaddingValues(horizontal = horizontalPadding),
                flingBehavior = PagerDefaults.flingBehavior(
                    state = pagerState,
                    pagerSnapDistance = PagerSnapDistance.atMost(1),
                    snapPositionalThreshold = 0.0f,
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(pagerBlockHeight)
                    .padding(top = pagerTopPadding)
            ) { page ->

                val current = pagerState.currentPage
                val rawOffset = (current - page + pagerState.currentPageOffsetFraction)
                val offset = rawOffset.absoluteValue.coerceIn(0f, 1f)

                val imageUrl = carouselList.getOrNull(page)?.imageUrl.orEmpty()

                CarouselCard(
                    imageUrl,
                    isEnable,
                    maxScaleX,
                    maxScaleY,
                    sideWidth,
                    sideHeight,
                    offset,
                    labelGap,
                )
            }

            if (isEnable) {
                Box(
                    modifier = Modifier
                        .fillMaxSize(),
                    contentAlignment = Alignment.BottomCenter
                ) {

                    val currentIndex = pagerState.currentPage.coerceIn(0, size - 1)
                    val frac = pagerState.currentPageOffsetFraction

                    val incomingIndex = if (frac <= 0f)
                        (currentIndex + 1).coerceIn(0, size - 1)
                    else
                        (currentIndex - 1).coerceIn(0, size - 1)

                    val showIncoming = kotlin.math.abs(frac) > 0.5f
                    val safeTargetIndex = (if (showIncoming) incomingIndex else currentIndex)
                        .coerceIn(0, size - 1)

                    val label = carouselList.getOrNull(safeTargetIndex)?.name

                    AnimatedContent(
                        targetState = label,
                        transitionSpec = { fadeIn(tween(300)) togetherWith fadeOut(tween(300)) },
                    ) { textValue ->
                        Text(
                            text = if (isEnable) textValue.orEmpty() else "",
                        )
                    }
                }
            }
        }
    }
}