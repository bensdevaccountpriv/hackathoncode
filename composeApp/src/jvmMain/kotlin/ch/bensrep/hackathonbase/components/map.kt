package ch.bensrep.hackathonbase.components

import androidx.compose.runtime.Composable
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.rememberTextMeasurer
import ch.bensrep.hackathonbase.States.Worldstate
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp

@Composable
fun Map() { // Note: Components should be capitalized (Map, not map)
    val textMeasurer = rememberTextMeasurer()

    Box(modifier = Modifier.fillMaxSize().aspectRatio(1f)) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val scale = size.width / 10000f

            Worldstate.currentWorldData?.Locations?.forEach { entity ->
                val pixelX = entity.Coordinates.X.toFloat() * scale
                val pixelY = entity.Coordinates.Y.toFloat() * scale

                // Draw directly using the Compose DrawScope extension
                drawText(
                    textMeasurer = textMeasurer,
                    text = entity.Icon,
                    topLeft = Offset(pixelX, pixelY),
                    style = TextStyle(fontSize = 20.sp)
                )
            }
        }
    }
}