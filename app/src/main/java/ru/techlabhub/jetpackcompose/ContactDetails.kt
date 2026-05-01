package ru.techlabhub.jetpackcompose

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.techlabhub.jetpackcompose.ui.theme.JetpackComposeTheme
import java.util.Locale

/** Инициалы: первая буква имени и первая буква фамилии (регистр по умолчанию для локали). */
fun contactInitials(contact: Contact): String =
    (contact.name.take(1) + contact.familyName.take(1)).uppercase(Locale.getDefault())

/** Аватар: либо drawable-фото, либо серый круг (circle.xml + tint) с инициалами по центру. */
@Composable
fun ContactAvatar(contact: Contact, modifier: Modifier = Modifier) {
    val circleSize = 144.dp
    val photoWidth = 168.dp
    val photoHeight = 208.dp

    if (contact.imageRes != null) {
        Image(
            painter = painterResource(id = contact.imageRes),
            contentDescription = null,
            modifier = modifier
                .width(photoWidth)
                .height(photoHeight)
                .clip(RoundedCornerShape(10.dp)),
            contentScale = ContentScale.Crop,
        )
    } else {
        Box(
            modifier = modifier.size(circleSize),
            contentAlignment = Alignment.Center,
        ) {
            Image(
                painter = painterResource(id = R.drawable.circle),
                contentDescription = null,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.FillBounds,
                // Перекрашиваем вектор круга в светло-серый «бейдж» под инициалы.
            colorFilter = ColorFilter.tint(Color(0xFFBDBDBD)),
            )
            Text(
                text = contactInitials(contact),
                color = Color.Black,
                fontSize = 28.sp,
                fontWeight = FontWeight.SemiBold,
            )
        }
    }
}

/** Строка «подпись — значение»: две колонки с равным weight, подпись к правому краю своей половины. */
@Composable
fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 8.dp),
        verticalAlignment = Alignment.Top,
    ) {
        Box(
            modifier = Modifier.weight(1f),
            contentAlignment = Alignment.CenterEnd,
        ) {
            Text(
                text = "$label:",
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.End,
                modifier = Modifier.fillMaxWidth(),
            )
        }
        Spacer(modifier = Modifier.width(10.dp))
        Box(
            modifier = Modifier.weight(1f),
            contentAlignment = Alignment.CenterStart,
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Start,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

/** Экран карточки контакта: шапка, аватар/ФИО, звезда избранного, телефон/адрес и опционально email. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactDetails(contact: Contact, modifier: Modifier = Modifier) {
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("FirstComposeProject") },
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                // Длинный адрес/email не обрезаем — экран можно прокрутить.
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            ContactAvatar(contact = contact)

            Spacer(modifier = Modifier.height(20.dp))

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                // Первая строка ФИО: имя и при наличии отчество; без отчества — только имя.
                val firstLine = buildString {
                    append(contact.name)
                    contact.surname?.let { append(" $it") }
                }
                Text(
                    text = firstLine,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = contact.familyName,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp,
                    )
                    // Звезда только для контактов с флагом избранного.
                    if (contact.isFavorite) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Image(
                            painter = painterResource(id = android.R.drawable.star_big_on),
                            contentDescription = null,
                            modifier = Modifier.size(26.dp),
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(36.dp))

            // Подписи берём из strings.xml (локализация).
            InfoRow(label = stringResource(R.string.phone), value = contact.phone)
            InfoRow(label = stringResource(R.string.address), value = contact.address)
            contact.email?.let { mail ->
                InfoRow(label = stringResource(R.string.email), value = mail)
            }
        }
    }
}

private val previewContactNoPhotoFavorite = Contact(
    name = "Евгений",
    surname = "Андреевич",
    familyName = "Лукашин",
    imageRes = null,
    isFavorite = true,
    phone = "+7 495 495 95 95",
    address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12",
    email = "ELukashin@practicum.ru",
)

private val previewContactPhotoNotFavorite = Contact(
    name = "Василий",
    surname = null,
    familyName = "Кузякин",
    imageRes = R.drawable.contact_profile_sample,
    isFavorite = false,
    phone = " --- ",
    address = "Ивановская область, дер. Крутово, д. 4",
    email = null,
)

@Preview(name = "ProfileWithoutPhotoPreview", showSystemUi = true)
@Composable
fun ProfileWithoutPhotoPreview() {
    JetpackComposeTheme {
        ContactDetails(contact = previewContactNoPhotoFavorite)
    }
}

@Preview(name = "ProfileWithPhotoPreview", showSystemUi = true)
@Composable
fun ProfileWithPhotoPreview() {
    JetpackComposeTheme {
        ContactDetails(contact = previewContactPhotoNotFavorite)
    }
}
