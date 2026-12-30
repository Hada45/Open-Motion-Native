package app.absentmotion.ui.adaptive

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.addPathNodes
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import app.absentmotion.platform.LocalContext
import app.absentmotion.platform.asImageBitmap
import app.absentmotion.ui.editor.LocalWide
import app.absentmotion.ui.theme.windowFadeIn

class AdaptiveSpace(val width: Dp, val height: Dp) {
    val landscape: Boolean get() = width > height
    val wide: Boolean get() = width >= WideFrom
    val columns: Int get() = ((width + Gap) / (ColumnMin + Gap)).toInt().coerceIn(1, 3)
}

val LocalAdaptiveSpace = staticCompositionLocalOf<AdaptiveSpace?> { null }

val WideFrom = 720.dp
private val ColumnMin = 340.dp
private val Gap = 24.dp
private val CardMaxWidth = 1100.dp
private val CardMaxHeight = 800.dp

fun adaptiveWindowSize(width: Dp, height: Dp): DpSize = DpSize(minOf(width, CardMaxWidth), minOf(height, CardMaxHeight))

@Composable
fun AdaptiveWindow(content: @Composable () -> Unit) {
    AdaptiveWindow(CardMaxWidth, CardMaxHeight, content = content)
}

@Composable
internal fun Modifier.scrimTap(onTap: () -> Unit): Modifier {
    val tap by rememberUpdatedState(onTap)
    return pointerInput(Unit) { detectTapGestures(onLongPress = {}) { if (app.absentmotion.ui.theme.Scrims.closes) tap() } }
}

@Composable
fun AdaptiveWindow(maxCardWidth: Dp, maxCardHeight: Dp, heightRatio: Float? = null, corner: Dp = 16.dp, onDismiss: (() -> Unit)? = null, dim: Float = 0.6f, content: @Composable () -> Unit) {
    BoxWithConstraints(
        Modifier.fillMaxSize().windowFadeIn().background(Color.Black.copy(alpha = dim))
            .then(if (onDismiss != null) Modifier.scrimTap(onDismiss) else Modifier.pointerInput(Unit) { detectTapGestures { } })
            .systemBarsPadding().padding(24.dp),
        contentAlignment = Alignment.Center,
    ) {
        val width = minOf(maxWidth, maxCardWidth)
        val height = minOf(maxHeight, maxCardHeight, heightRatio?.let { width * it } ?: maxCardHeight)
        Box(
            Modifier.size(width, height).shadow(24.dp, RoundedCornerShape(corner)).clip(RoundedCornerShape(corner))
                .then(if (onDismiss != null) Modifier.pointerInput(Unit) { detectTapGestures { } } else Modifier),
        ) {
            CompositionLocalProvider(LocalWide provides false, LocalAdaptiveSpace provides AdaptiveSpace(width, height)) { content() }
        }
    }
}

private val LogoBg = Color(0xFF0B0E17)

internal val LogoMark: ImageVector = ImageVector.Builder("OpenMotionLogo", 108.dp, 108.dp, 108f, 108f).apply {
    listOf(
        "M59.65,34.96 Q59.25,34.47 59.86,34.31 L63.46,33.37 Q64.38,33.13 64.69,34.03 L65.51,36.4 Q65.72,37 65.11,37.18 L62.7,37.89 Q62.25,38.02 61.94,37.66 Z",
        "M53.1,36.93 Q52.7,36.45 53.3,36.26 L56.2,35.37 Q56.8,35.18 57.21,35.66 L59.47,38.33 Q59.88,38.81 59.27,38.97 L56,39.8 Q55.54,39.92 55.24,39.55 Z",
        "M46.32,38.98 Q45.91,38.5 46.52,38.32 L49.57,37.41 Q50.17,37.23 50.57,37.73 L52.77,40.45 Q53.17,40.94 52.56,41.09 L49.29,41.86 Q48.83,41.97 48.53,41.61 Z",
        "M40.31,41.5 Q40.31,40.23 41.53,39.91 L43.33,39.45 Q43.94,39.29 44.32,39.79 L45.78,41.67 Q46.07,42.05 45.62,42.18 L43.2,42.91 Q42.91,43 42.63,43.1 L42.57,43.13 Q42.28,43.23 42.28,43.54 L42.28,45.05 Q42.28,45.52 42.76,45.52 L50.88,45.52 Q51.51,45.52 51.32,46.12 L50.36,49.18 Q50.17,49.78 49.54,49.78 L41.41,49.78 Q40.31,49.78 40.31,48.68 Z",
        "M45.99,75.27 Q43.94,75.27 44.51,73.3 L52.74,44.77 Q53.25,43 55.1,43 L55.51,43 Q57.35,43 58.64,44.32 L66.53,52.46 Q67.3,53.25 68.04,52.44 L75.13,44.67 Q77.24,42.36 80.36,42.36 L81.06,42.36 Q84.18,42.36 84.18,45.49 L84.18,67.46 Q84.18,70.61 81.03,70.61 L75.98,70.61 Q73.45,70.61 73.45,68.09 L73.45,57.67 Q73.45,56.88 72.92,57.46 L68.23,62.55 Q67.06,63.83 65.84,62.59 L58.86,55.55 Q58.3,54.99 58.07,55.74 L52.74,73.31 Q52.15,75.27 50.09,75.27 Z",
        "M24.96,52.78 L32.38,52.78 A1.14,1.14 0 0 1 32.38,55.07 L24.96,55.07 A1.14,1.14 0 0 1 24.96,52.78 Z",
        "M36.4,52.78 L47.69,52.78 A1.14,1.14 0 0 1 47.69,55.07 L36.4,55.07 A1.14,1.14 0 0 1 36.4,52.78 Z",
        "M28.67,58.74 L38.61,58.74 A1.14,1.14 0 0 1 38.61,61.03 L28.67,61.03 A1.14,1.14 0 0 1 28.67,58.74 Z",
        "M42.64,58.74 L45.71,58.74 A1.14,1.14 0 0 1 45.71,61.03 L42.64,61.03 A1.14,1.14 0 0 1 42.64,58.74 Z",
        "M36.4,64.54 L43.74,64.54 A1.14,1.14 0 0 1 43.74,66.83 L36.4,66.83 A1.14,1.14 0 0 1 36.4,64.54 Z",
    ).forEach {
        addPath(addPathNodes(it), fill = SolidColor(Color.White))
    }
}.build()

@Composable
fun AppLogo(size: Dp, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val logo = remember(context) {
        runCatching {
            context.assets.open("logo.png").use { android.graphics.BitmapFactory.decodeStream(it) }?.asImageBitmap()
        }.getOrNull()
    }
    Box(modifier.size(size).clip(RoundedCornerShape(size * 0.22f)).background(LogoBg)) {
        if (logo != null) {
            Image(logo, null, Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
        } else {
            Image(LogoMark, null, Modifier.fillMaxSize())
        }
    }
}

@Composable
fun adaptiveWindowIsWide(): Boolean {
    val screen = LocalConfiguration.current
    return screen.screenWidthDp > screen.screenHeightDp && screen.screenWidthDp.dp - 48.dp >= WideFrom
}
