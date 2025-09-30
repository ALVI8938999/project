package com.example.magazinbuvi.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.magazinbuvi.R

@Composable
fun ProductIllustration(
    imageName: String,
    modifier: Modifier = Modifier
        .fillMaxWidth()
        .aspectRatio(220f / 160f),
    @DrawableRes fallback: Int = R.drawable.shoe_placeholder
) {
    val context = LocalContext.current
    val isRemoteImage = imageName.startsWith("http", ignoreCase = true)
    if (isRemoteImage) {
        AsyncImage(
            model = ImageRequest.Builder(context)
                .data(imageName)
                .crossfade(true)
                .build(),
            placeholder = painterResource(fallback),
            error = painterResource(fallback),
            contentDescription = null,
            modifier = modifier,
            contentScale = ContentScale.Crop
        )
    } else {
        val resId = remember(imageName) {
            val identifier = context.resources.getIdentifier(imageName, "drawable", context.packageName)
            if (identifier != 0) identifier else fallback
        }

        AsyncImage(
            model = ImageRequest.Builder(context)
                .data(resId)
                .build(),
            placeholder = painterResource(fallback),
            error = painterResource(fallback),
            contentDescription = null,
            modifier = modifier,
            contentScale = ContentScale.Crop
        )
    }
}
