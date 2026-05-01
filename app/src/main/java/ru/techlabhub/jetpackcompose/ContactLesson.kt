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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ru.techlabhub.jetpackcompose.ui.theme.JetpackComposeTheme

data class Contact(
    val name: String,
    val surname: String? = null,
    val familyName: String,
    val isFavorite: Boolean = false,
    val phone: String,
    val address: String,
)

@Composable
fun ContactColumn(contact: Contact) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .background(Color.LightGray)
            .padding(8.dp),
    ) {
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text("Имя: ${contact.name}")
            Text("Отчество: ${contact.surname.orEmpty()}")
            Text("Фамилия: ${contact.familyName}")
            Text("Мобильный телефон: ${contact.phone}")
            Text("Адрес: ${contact.address}")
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

@Composable
fun ContactDetailColumn(contact: Contact) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(color = Color.LightGray)
                .weight(0.25f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                style = MaterialTheme.typography.headlineSmall,
                text = "${contact.name} ${contact.surname.orEmpty()}".trim(),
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
            Text("Мобильный телефон: ${contact.phone}")
            Text("Адрес: ${contact.address}")
        }
    }
}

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
                    surname = "Егорович",
                    familyName = "Кузякин",
                    phone = " --- ",
                    address = "Ивановская область, дер. Крутово, д. 4",
                    isFavorite = true,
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
