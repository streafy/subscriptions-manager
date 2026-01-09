package ru.nsu.subscriptionsmanager.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import ru.nsu.subscriptionsmanager.data.Subscription
import ru.nsu.subscriptionsmanager.ui.theme.Background
import ru.nsu.subscriptionsmanager.ui.theme.Secondary
import ru.nsu.subscriptionsmanager.ui.theme.TextPrimary
import ru.nsu.subscriptionsmanager.ui.theme.TextSecondary


@Composable
fun SubscriptionDetailsScreen(
    subscription: Subscription,
    onBack: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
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
                "Детали подписки",
                style = MaterialTheme.typography.headlineLarge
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
                Text(
                    subscription.name,
                    color = TextPrimary,
                    style = MaterialTheme.typography.headlineMedium
                )
                Text(
                    subscription.category,
                    color = TextSecondary,
                    style = MaterialTheme.typography.labelMedium
                )
                Spacer(Modifier.height(16.dp))
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column {
                        Text(
                            "Стоимость",
                            color = TextSecondary,
                            style = MaterialTheme.typography.labelMedium
                        )
                        Text(
                            "${subscription.price} ₽",
                            color = TextPrimary,
                            style = MaterialTheme.typography.headlineMedium
                        )
                    }
                    Column {
                        Text(
                            "Периодичность",
                            color = TextSecondary,
                            style = MaterialTheme.typography.labelMedium
                        )
                        Text(
                            subscription.period,
                            color = TextPrimary,
                            style = MaterialTheme.typography.headlineMedium
                        )
                    }
                }

                Spacer(Modifier.height(16.dp))

                Text(
                    "Следующее списание: ${subscription.nextDate}",
                    color = TextSecondary,
                    style = MaterialTheme.typography.labelMedium
                )

                Spacer(Modifier.height(20.dp))

                Button(
                    onClick = onDelete,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Secondary
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Удалить")
                }
            }
        }

        Spacer(Modifier.height(40.dp))

        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Background),
            elevation = CardDefaults.cardElevation(4.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(16.dp)) {
                Text(
                    "История списаний",
                    color = TextPrimary,
                    style = MaterialTheme.typography.headlineMedium,
                )
                Spacer(Modifier.height(25.dp))
                subscription.history.forEach {
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            it.date,
                            color = TextSecondary,
                            style = MaterialTheme.typography.labelMedium
                        )
                        Text(
                            "${it.amount} ₽", color = TextPrimary,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                }
            }
        }
    }
}

