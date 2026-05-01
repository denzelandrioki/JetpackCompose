package ru.techlabhub.jetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import ru.techlabhub.jetpackcompose.ui.theme.JetpackComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Контент может заходить под системные панели; отступы задаются внутри Scaffold у экранов.
        enableEdgeToEdge()
        setContent {
            JetpackComposeTheme {
                // Демонстрационный контакт — тот же сценарий, что и в превью без фото.
                ContactDetails(contact = demoContactForMainActivity())
            }
        }
    }
}

/** Тестовые данные для запуска приложения на устройстве / эмуляторе. */
private fun demoContactForMainActivity(): Contact =
    Contact(
        name = "Евгений",
        surname = "Андреевич",
        familyName = "Лукашин",
        imageRes = null,
        isFavorite = true,
        phone = "+7 495 495 95 95",
        address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12",
        email = "ELukashin@practicum.ru",
    )