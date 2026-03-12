package com.example.streamflix.presentation.ui.components

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage
import com.example.streamflix.presentation.ui.theme.Dimens.size120
import com.example.streamflix.presentation.ui.theme.Dimens.size18
import com.example.streamflix.presentation.ui.theme.Dimens.size2
import com.example.streamflix.presentation.ui.theme.Dimens.size36
import com.example.streamflix.presentation.ui.theme.Dimens.size60


@Composable
fun ProfileAvatarPicker(
    selectedImageUri: Uri?,
    onPickImage: () -> Unit
) {

    Box(
        modifier = Modifier
            .size(size120)
            .clickable { onPickImage() },
        contentAlignment = Alignment.Center
    ) {

        // Avatar
        Box(
            modifier = Modifier
                .matchParentSize()
                .clip(CircleShape)
                .background(Color.DarkGray)
        ) {

            if (selectedImageUri != null) {
                AsyncImage(
                    model = selectedImageUri,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            } else {
                Icon(
                    Icons.Default.Person,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier
                        .size(size60)
                        .align(Alignment.Center)
                )
            }
        }

        // Edit Icon overlay
        Box(
            modifier = Modifier
                .size(size36)
                .align(Alignment.BottomEnd)
                .clip(CircleShape)
                .background(Color.Red)
                .border(size2, Color.Black, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Default.Edit,
                contentDescription = "Edit Profile Image",
                tint = Color.White,
                modifier = Modifier.size(size18)
            )
        }
    }
}