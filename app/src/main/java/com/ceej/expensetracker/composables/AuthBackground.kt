package com.ceej.expensetracker.composables

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.ceej.expensetracker.R

@Composable
fun AuthBackground(
    content: @Composable BoxScope.() -> Unit
) {
    val lowerBackGround = if (androidx.compose.foundation.isSystemInDarkTheme()) {
        MaterialTheme.colorScheme.surface
    } else {
        MaterialTheme.colorScheme.background
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(lowerBackGround)
    ) {
        Image(
            painter = painterResource(id = R.drawable.app_bg),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(414f / 600f)
                .align(Alignment.TopCenter),
            contentScale = ContentScale.FillBounds
        )
        content()
    }
    TODO("DARK MODE IMPLEMENTATION PLS CONTINUE")
}