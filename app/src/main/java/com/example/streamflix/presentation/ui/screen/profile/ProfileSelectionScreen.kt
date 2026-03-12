package com.example.streamflix.presentation.ui.screen.profile

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.streamflix.presentation.model.Profile
import com.example.streamflix.presentation.ui.theme.Dimens.fontSize16
import com.example.streamflix.presentation.ui.theme.Dimens.fontSize30
import com.example.streamflix.presentation.ui.theme.Dimens.size10
import com.example.streamflix.presentation.ui.theme.Dimens.size110
import com.example.streamflix.presentation.ui.theme.Dimens.size2
import com.example.streamflix.presentation.ui.theme.Dimens.size40
import com.example.streamflix.presentation.ui.theme.Dimens.size80
import com.example.streamflix.utils.Demo.profiles

@Composable
fun ProfileSelectionScreen(
    profiles: List<Profile>,
    onProfileSelected: (Profile) -> Unit,
    onAddProfile: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(top = size80),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Who's Watching?",
            color = Color.White,
            fontSize = fontSize30,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(size40))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(30.dp),
            verticalArrangement = Arrangement.spacedBy(30.dp),
            modifier = Modifier.padding(horizontal = 40.dp)
        ) {

            items(profiles) { profile ->

                ProfileItem(
                    profile = profile,
                    onClick = { onProfileSelected(profile) }
                )

            }

            item {
                AddProfileItem(onClick = onAddProfile)
            }
        }
    }
}


@Composable
fun ProfileItem(
    profile: Profile,
    onClick: () -> Unit
) {

    var selected by remember { mutableStateOf(false) }

    val scale by animateFloatAsState(
        targetValue = if (selected) 1.1f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy
        )
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .scale(scale)
            .clickable {
                selected = true
                onClick()
            }
    ) {

        Box(
            modifier = Modifier
                .size(110.dp)
                .clip(CircleShape)
                .border(
                    width = if (selected) 3.dp else 0.dp,
                    color = Color.Red,
                    shape = CircleShape
                )
        ) {

            AsyncImage(
                model = profile.avatar,
                contentDescription = profile.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = profile.name,
            color = Color.White,
            fontSize = fontSize16
        )
    }
}

@Composable
fun AddProfileItem(
    onClick: () -> Unit
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { onClick() }
    ) {

        Box(
            modifier = Modifier
                .size(size110)
                .clip(CircleShape)
                .border(size2, Color.Gray, CircleShape),
            contentAlignment = Alignment.Center
        ) {

            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Add Profile",
                tint = Color.White,
                modifier = Modifier.size(size40)
            )
        }

        Spacer(modifier = Modifier.height(size10))

        Text(
            text = "Add Profile",
            color = Color.Gray,
            fontSize = fontSize16
        )
    }
}


@Preview(showBackground = true)
@Composable
fun ProfilePreview() {

    ProfileSelectionScreen(
        profiles = profiles,
        onProfileSelected = {},
        onAddProfile = {}
    )
}

