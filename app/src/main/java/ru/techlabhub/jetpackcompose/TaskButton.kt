package ru.techlabhub.jetpackcompose

import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.techlabhub.jetpackcompose.ui.theme.JetpackComposeTheme

/** Пример кнопки Material 3: скругление, обводка, тень 4 dp, светлый фон и чёрный текст. */
@OptIn(ExperimentalMaterial3Api::class)
@Preview(name = "portrait", showSystemUi = true)
@Composable
fun ButtonPreview() {
    JetpackComposeTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text("FirstComposeProject") },
                )
            },
        ) { innerPadding ->
            Button(
                onClick = { Log.d("ButtonPreview", "Кнопка нажата") },
                // Учитываем системные отступы Scaffold и растягиваем кнопку по ширине контента.
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                enabled = true,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(2.dp, Color.Gray),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.LightGray,
                    contentColor = Color.Black,
                ),
                content = { Text(text = "Нажми на меня") },
            )
        }
    }
}
