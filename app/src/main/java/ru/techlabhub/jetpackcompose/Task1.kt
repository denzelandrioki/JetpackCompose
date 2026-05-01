package ru.techlabhub.jetpackcompose

import android.graphics.Color as AndroidColor
import android.widget.ImageView
import android.widget.TextView
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.unit.dp
import ru.techlabhub.jetpackcompose.ui.theme.JetpackComposeTheme

/** Круг с инициалами: круг на всю доступную высоту в родителе, текст по центру. */
@Composable
fun RoundInitials(initials: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center,
    ) {
        // ViewInterop: ImageView вместо Compose Image (урок View ↔ Compose).
        AndroidView(
            factory = { context ->
                ImageView(context).apply {
                    scaleType = ImageView.ScaleType.FIT_XY
                    setImageResource(R.drawable.circle)
                }
            },
            modifier = Modifier
                .fillMaxHeight()
                .aspectRatio(1f),
        )
        AndroidView(
            factory = { context ->
                TextView(context).apply {
                    setTextColor(AndroidColor.BLACK)
                }
            },
            modifier = Modifier.align(Alignment.Center),
            update = { view ->
                view.text = initials
            },
        )
    }
}

/** Серый контейнер на всю ширину (100 dp): внутри — отступы 16 dp и блок с инициалами. */
@Composable
fun BoxTask() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .background(Color.LightGray),
    ) {
        RoundInitials(
            initials = "АБ",
            modifier = Modifier
                .fillMaxSize()
                .padding(vertical = 16.dp),
        )
    }
}

// Превью со status bar: фиксированный отступ; на устройстве — учёт системных панелей.
@Composable
private fun Modifier.task1PreviewSafeArea(): Modifier =
    if (LocalInspectionMode.current) {
        this.padding(top = 48.dp)
    } else {
        this.systemBarsPadding()
    }

@Preview(name = "RoundInitials", showSystemUi = true)
@Composable
fun RoundInitialsPreview() {
    JetpackComposeTheme {
        RoundInitials(initials = "АБ")
    }
}

@Preview(name = "portrait", showSystemUi = true)
@Composable
fun Task1Preview() {
    JetpackComposeTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .task1PreviewSafeArea(),
        ) {
            BoxTask()
        }
    }
}
