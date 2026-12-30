package com.mochyy.mochymusic.ui.screens.setup.welcome

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.runtime.FloatState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.mochyy.mochymusic.R
import kotlin.math.sin

internal object GirlArt {
    const val FrameWidth = 1024f
    const val FrameHeight = 1536f
}

@Composable
internal fun WelcomeGirl(seconds: FloatState, modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(R.drawable.cascade_welcome),
        contentDescription = null,
        contentScale = ContentScale.Fit,
        modifier = modifier.graphicsLayer {
            compositingStrategy = CompositingStrategy.Offscreen
            translationY = size.height * 0.007f * sin(seconds.floatValue * 1.57f)
        }.drawWithCache {
                val mask = Brush.verticalGradient(0.76f to Color.Black, 1f to Color.Transparent)
                onDrawWithContent {
                    drawContent()
                    drawRect(mask, blendMode = BlendMode.DstIn)
                }
            },
    )
}
