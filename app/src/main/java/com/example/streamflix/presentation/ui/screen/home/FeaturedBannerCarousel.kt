package com.example.streamflix.presentation.ui.screen.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.streamflix.data.model.Movie
import com.example.streamflix.presentation.ui.components.DotsIndicator
import com.example.streamflix.presentation.ui.components.FeaturedBanner
import com.example.streamflix.presentation.ui.theme.Dimens.size16

@Composable
fun FeaturedBannerCarousel(
    movies: List<Movie>,
    onMovieClick: (Movie) -> Unit
) {

    val pagerState = rememberPagerState(
        pageCount = { movies.size }
    )

    val listState = rememberLazyListState()
    val size = movies.size

    Column {

        HorizontalPager(
            state = pagerState
        ) { page ->

            val movie = movies[page]

            FeaturedBanner(
                movie = movie,
                onMovieClick = onMovieClick,
                listState = listState
            )
        }
        if(size >=2){
            DotsIndicator(
                totalDots = size,
                selectedIndex = pagerState.currentPage,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(size16)
            )
        }
    }
}