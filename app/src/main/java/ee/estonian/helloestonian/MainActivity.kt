package ee.estonian.helloestonian.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ee.estonian.helloestonian.ui.theme.HelloEstonianTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HelloEstonianTheme {
                CardWithExamplesAndTranslations()
            }
        }
    }
}

@Composable
fun CardWithExamplesAndTranslations() {
    // Данные одной карточки
    val estWord = "töö"
    val rusWords = listOf("работа", "занятие", "труд")
    val examples = listOf(
        "Mul on täna palju tööd." to "У меня сегодня много работы.",
        "Töö meeldib mulle." to "Мне нравится работа.",
        "See töö on keeruline." to "Эта работа сложная."
    )

    var exampleIndex by remember { mutableStateOf(0) }
    var showWordTranslation by remember { mutableStateOf(false) }
    var showSentenceTranslation by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .wrapContentSize(Alignment.Center),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Эстонское слово — крупно, жирно, по центру
        Text(
            text = estWord,
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(bottom = 16.dp)
        )

        // Пример фразы с кнопкой "+"
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text(
                text = examples[exampleIndex].first,
                fontSize = 22.sp,
                modifier = Modifier.padding(end = 8.dp)
            )
            // Кнопка "+"
            IconButton(
                onClick = {
                    exampleIndex = (exampleIndex + 1) % examples.size
                    showSentenceTranslation = false // скрываем перевод при смене примера
                }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Следующий пример")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Кнопка "Слово" (показывает перевод слова)
        Button(
            onClick = { showWordTranslation = !showWordTranslation },
            modifier = Modifier
                .fillMaxWidth(0.5f)
                .align(Alignment.CenterHorizontally)
        ) {
            Text("Слово", fontSize = 20.sp)
        }
        if (showWordTranslation) {
            Text(
                text = rusWords.joinToString(", "),
                fontSize = 20.sp,
                color = Color(0xFF4477AA),
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Кнопка "Фраза" (показывает перевод фразы)
        Button(
            onClick = { showSentenceTranslation = !showSentenceTranslation },
            modifier = Modifier
                .fillMaxWidth(0.5f)
                .align(Alignment.CenterHorizontally)
        ) {
            Text("Фраза", fontSize = 20.sp)
        }
        if (showSentenceTranslation) {
            Text(
                text = examples[exampleIndex].second,
                fontSize = 20.sp,
                color = Color(0xFF4477AA),
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }
    }
}
