package com.example.streamflix.presentation.ui.screen.profile

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import com.example.streamflix.presentation.ui.components.ProfileAvatarPicker
import com.example.streamflix.presentation.ui.theme.Dimens.fontSize16
import com.example.streamflix.presentation.ui.theme.Dimens.fontSize28
import com.example.streamflix.presentation.ui.theme.Dimens.size12
import com.example.streamflix.presentation.ui.theme.Dimens.size24
import com.example.streamflix.presentation.ui.theme.Dimens.size32
import com.example.streamflix.presentation.ui.theme.Dimens.size52
import com.example.streamflix.presentation.ui.theme.Dimens.size56


@Composable
fun AddProfileScreen(
    onBack: () -> Unit,
    onProfileCreated: (String, Uri?) -> Unit
) {

    var name by remember { mutableStateOf("") }
    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }

    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        selectedImageUri = uri
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF0F0F0F),
                        Color(0xFF1B1B2F),
                        Color.Black
                    )
                )
            )
    ) {

        IconButton(
            onClick = onBack,
            modifier = Modifier.padding(start = size12, top = size24)
        ) {
            Icon(
                Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = null,
                tint = Color.White
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(size24),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(size24))

            Text(
                text = "Add Profile",
                color = Color.White,
                fontSize = fontSize28,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(size32))

            // Avatar picker
            ProfileAvatarPicker(
                selectedImageUri = selectedImageUri,
                onPickImage = {
                    imagePickerLauncher.launch(
                        PickVisualMediaRequest(
                            ActivityResultContracts.PickVisualMedia.ImageOnly
                        )
                    )
                }
            )

            Spacer(modifier = Modifier.height(size24))

            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                placeholder = { Text("Profile Name") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(size56),
                shape = RoundedCornerShape(size12),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color.Red,
                    unfocusedBorderColor = Color.Gray,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    cursorColor = Color.Red
                )
            )

            Spacer(modifier = Modifier.height(size32))

            Button(
                onClick = { onProfileCreated(name, selectedImageUri) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(size52),
                shape = RoundedCornerShape(size12),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Red
                )
            ) {
                Text(
                    text = "Create Profile",
                    fontSize = fontSize16,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}