package ru.nsu.subscriptionsmanager.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import ru.nsu.subscriptionsmanager.data.Subscription
import ru.nsu.subscriptionsmanager.ui.components.InputField
import ru.nsu.subscriptionsmanager.ui.components.InputType
import ru.nsu.subscriptionsmanager.ui.theme.Background
import ru.nsu.subscriptionsmanager.ui.theme.Primary
import ru.nsu.subscriptionsmanager.ui.theme.TextPrimary
import kotlin.random.Random

@Composable
fun AddSubscriptionScreen(
    onAdd: (Subscription) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var name by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var nextDate by remember { mutableStateOf("") }
    var period by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBack) {
                Icon(
                    Icons.AutoMirrored.Default.ArrowBack,
                    contentDescription = "Назад",
                    tint = TextPrimary
                )
            }

            Spacer(Modifier.width(8.dp))

            Text(
                text = "Добавить подписку",
                style = MaterialTheme.typography.headlineLarge,
                color = TextPrimary
            )
        }

        Spacer(Modifier.height(16.dp))

        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Background),
            elevation = CardDefaults.cardElevation(4.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(16.dp)) {
                InputField(
                    label = "Название сервиса",
                    value = name,
                    onValueChange = { name = it }
                )
                InputField(
                    label = "Стоимость",
                    value = price,
                    onValueChange = { price = it },
                    type = InputType.Number
                )
                InputField(
                    label = "Дата следующего списания",
                    value = nextDate,
                    onValueChange = { nextDate = it },
                    type = InputType.Date
                )
                InputField(
                    label = "Периодичность",
                    value = period,
                    onValueChange = { period = it }
                )
                InputField(
                    label = "Категория",
                    value = category,
                    onValueChange = { category = it }
                )
                Spacer(Modifier.height(20.dp))
                Button(
                    onClick = {
                        onAdd(
                            Subscription(
                                id = Random.nextInt(),
                                name = name,
                                price = price.toIntOrNull() ?: 0,
                                nextDate = nextDate,
                                period = period,
                                category = category,
                                history = listOf()
                            )
                        )
                        onBack()
                    },
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Primary
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "Добавить подписку",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.White
                    )
                }
            }
        }
    }
}