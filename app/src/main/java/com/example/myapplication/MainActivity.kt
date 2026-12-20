package com.example.myapplication

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapplication.ui.theme.MyApplicationTheme
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp


//class MainActivity : ComponentActivity() {
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContent {
//            MyApplicationTheme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }
//            }
//        }
//    }
//}

// Project 6
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        Greeting("Android")
    }
}

// 1. Круг исходного размера в правом верхнем углу на чёрном фоне 240x120.dp
@Composable
fun CircleTopEnd() {
    Box(
        modifier = Modifier
            .size(width = 240.dp, height = 120.dp)
            .background(Color.Black),
        contentAlignment = Alignment.TopEnd
    ) {
        Image(
            painter = painterResource(id = R.drawable.circle),
            contentDescription = "Оранжевый круг"
        )
    }
}

// 2. Круг по центру на синем фоне, растянутый по размерам, фиолетового цвета
@Composable
fun CircleCenterPurple() {
    Box(
        modifier = Modifier
            .size(width = 240.dp, height = 120.dp)
            .background(Color.Blue),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.circle),
            contentDescription = "Фиолетовый круг",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds,
            colorFilter = ColorFilter.tint(Color(0xFF7B1FA2))
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CirclesPreview() {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        CircleTopEnd()
        CircleCenterPurple()
    }
}







// Project 7
data class Contact(
    val firstName: String,
    val middleName: String,
    val lastName: String,
    val phone: String?,
    val address: String
)

@Composable
fun ContactColumn(contact: Contact) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(text = "Имя: ${contact.firstName}")
        Text(text = "Отчество: ${contact.middleName}")
        Text(text = "Фамилия: ${contact.lastName}")
        Text(text = "Мобильный телефон: ${contact.phone ?: "---"}")
        Text(text = "Адрес: ${contact.address}")
    }
}

@Composable
fun ContactCard(contact: Contact) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.LightGray)
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Имя: ${contact.firstName}")
        Text(text = "Отчество: ${contact.middleName}")
        Text(text = "Фамилия: ${contact.lastName}")
        Text(text = "Мобильный телефон: ${contact.phone ?: "---"}")
        Text(text = "Адрес: ${contact.address}")
    }
}

@Composable
fun ContactList(contacts: List<Contact>) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        contacts.forEach { contact ->
            ContactCard(contact)
        }
    }
}

@Composable
fun ContactRowCard(contact: Contact) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .background(Color.LightGray)
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Имя: ${contact.firstName}")
            Text(text = "Отчество: ${contact.middleName}")
            Text(text = "Фамилия: ${contact.lastName}")
            Text(text = "Мобильный телефон: ${contact.phone ?: "---"}")
            Text(text = "Адрес: ${contact.address}")
        }
        Image(
            painter = painterResource(id = android.R.drawable.btn_star_big_on),
            contentDescription = "Избранное",
            modifier = Modifier.size(32.dp)
        )
    }
}

private val sampleContacts = listOf(
    Contact(
        firstName = "Евгений",
        middleName = "Андреевич",
        lastName = "Лукашин",
        phone = "+7 495 495 95 95",
        address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12"
    ),
    Contact(
        firstName = "Василий",
        middleName = "Егорович",
        lastName = "Кузякин",
        phone = null,
        address = "Ивановская область, дер. Крутово, д. 4"
    ),
    Contact(
        firstName = "Людмила",
        middleName = "Прокофьевна",
        lastName = "Калугина",
        phone = "+7 495 788 78 78",
        address = "Москва, Большая Никитская, д. 43, кв. 290"
    )
)

@Preview(name = "1. ContactColumn", showBackground = true)
@Composable
fun ContactColumnPreview() {
    ContactColumn(sampleContacts[0])
}

@Preview(name = "2. ListPreview", showBackground = true)
@Composable
fun ListPreview() {
    ContactList(sampleContacts)
}

@Preview(name = "3. ContactRowPreview", showBackground = true)
@Composable
fun ContactRowPreview() {
    ContactRowCard(sampleContacts[0])
}


// Project 8
@Composable
fun WaterTracker() {
    var waterCount by remember { mutableIntStateOf(0) }
    var streakDays by remember { mutableIntStateOf(0) }

    val primaryColor = Color(0xFF365A94)
    val secondaryColor = Color(0xFF535D73)
    val buttonTextColor = Color.White

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Трекер воды",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = primaryColor
        )
        Spacer(modifier = Modifier.height(48.dp))
        Text(
            text = "$waterCount мл",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = secondaryColor
        )
        Spacer(modifier = Modifier.height(32.dp))
        Button(
            colors = ButtonDefaults.buttonColors(containerColor = primaryColor),
            onClick = { waterCount += 250 }
        ) {
            Text(
                text = "+250 мл",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = buttonTextColor
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            colors = ButtonDefaults.buttonColors(containerColor = secondaryColor),
            onClick = {
                if (waterCount >= 1500) {
                    streakDays++
                } else {
                    streakDays = 0
                }
                waterCount = 0
            }
        ) {
            Text(
                text = "Завершить день",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = buttonTextColor
            )
        }
        Spacer(modifier = Modifier.height(32.dp))
        Text(
            text = "Дней подряд (от 1500 мл): $streakDays",
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium,
            color = secondaryColor
        )
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun WaterTrackerPreview() {
    MyApplicationTheme {
        WaterTracker()
    }
}


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        WaterTracker()
                    }
                }
            }
        }
    }
}
