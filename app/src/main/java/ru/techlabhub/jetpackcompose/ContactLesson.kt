package ru.techlabhub.jetpackcompose

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.techlabhub.jetpackcompose.ui.theme.JetpackComposeTheme

/** Модель контакта для уроков и экрана детализации (фото и email опциональны). */
data class Contact(
    val name: String,
    val surname: String? = null,
    val familyName: String,
    val imageRes: Int? = null,
    val isFavorite: Boolean = false,
    val phone: String,
    val address: String,
    val email: String? = null,
)

/** Карточка в списке: текстовый столбец и при необходимости звезда справа по центру по вертикали. */
@Composable
fun ContactColumn(contact: Contact) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .background(Color.LightGray)
            .padding(8.dp),
    ) {
        // weight(1) отдаёт тексту всё место слева от звезды.
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            val nameLine = remember(contact.name) { "Имя: ${contact.name}" }
            val surnameLine = remember(contact.surname) {
                "Отчество: ${contact.surname.orEmpty()}"
            }
            val familyLine =
                remember(contact.familyName) { "Фамилия: ${contact.familyName}" }
            val phoneLine = remember(contact.phone) {
                "Мобильный телефон: ${contact.phone}"
            }
            val addressLine = remember(contact.address) { "Адрес: ${contact.address}" }
            Text(nameLine)
            Text(surnameLine)
            Text(familyLine)
            Text(phoneLine)
            Text(addressLine)
        }
        if (contact.isFavorite) {
            Image(
                modifier = Modifier
                    .padding(start = 16.dp)
                    .align(Alignment.CenterVertically),
                painter = painterResource(id = android.R.drawable.star_big_on),
                contentDescription = null,
            )
        }
    }
}

/** Экран контакта с долями высоты: верхняя четверть — ФИО на сером фоне, низ — телефон и адрес. */
@Composable
fun ContactDetailColumn(contact: Contact) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        // weight задаёт долю высоты родительского Column (нужен родитель с ограниченной высотой).
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(color = Color.LightGray)
                .weight(0.25f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            val fullNameLine = remember(contact.name, contact.surname) {
                "${contact.name} ${contact.surname.orEmpty()}".trim()
            }
            Text(
                style = MaterialTheme.typography.headlineSmall,
                text = fullNameLine,
            )
            Text(
                style = MaterialTheme.typography.headlineMedium,
                text = contact.familyName,
            )
        }
        Column(
            modifier = Modifier.weight(0.75f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            val phoneLine = remember(contact.phone) {
                "Мобильный телефон: ${contact.phone}"
            }
            val addressLine = remember(contact.address) {
                "Адрес: ${contact.address}"
            }
            Text(phoneLine)
            Text(addressLine)
        }
    }
}

/** Простой вертикальный список без LazyColumn (для небольшого числа элементов). */
@Composable
fun Contacts(items: List<Contact>) {
    Column {
        items.forEach { ContactColumn(it) }
    }
}

private val sampleContact = Contact(
    name = "Евгений",
    surname = "Андреевич",
    familyName = "Лукашин",
    phone = "+7 495 495 95 95",
    address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12",
)

@Preview(name = "Contact card", showSystemUi = true)
@Composable
fun ContactColumnPreview() {
    JetpackComposeTheme {
        ContactColumn(sampleContact)
    }
}

@Preview(name = "Contact detail", showSystemUi = true)
@Composable
fun ContactDetailColumnPreview() {
    JetpackComposeTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            ContactDetailColumn(sampleContact)
        }
    }
}

@Preview(name = "List", showSystemUi = true)
@Composable
fun ListPreview() {
    JetpackComposeTheme {
        Contacts(
            listOf(
                sampleContact,
                Contact(
                    name = "Василий",
                    surname = null,
                    familyName = "Кузякин",
                    phone = " --- ",
                    address = "Ивановская область, дер. Крутово, д. 4",
                    isFavorite = false,
                    imageRes = R.drawable.contact_profile_sample,
                ),
                Contact(
                    name = "Людмила",
                    surname = "Прокофьевна",
                    familyName = "Калугина",
                    phone = "+7 495 788 78 78",
                    address = "Москва, Большая Никитская, д. 43, кв. 290",
                ),
            ),
        )
    }
}
