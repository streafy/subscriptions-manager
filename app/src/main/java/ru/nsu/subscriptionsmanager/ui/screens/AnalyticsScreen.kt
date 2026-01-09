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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import ru.nsu.subscriptionsmanager.data.Subscription
import ru.nsu.subscriptionsmanager.ui.components.AnalyticsCard
import ru.nsu.subscriptionsmanager.ui.theme.TextPrimary
import ru.nsu.subscriptionsmanager.ui.theme.TextSecondary

@Composable
fun AnalyticsScreen(
    subscriptions: List<Subscription>,
    modifier: Modifier = Modifier
) {
    val categories = sumByCategory(subscriptions)
    val top = topSubscriptions(subscriptions)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp)
    ) {
        Text(
            text = "Аналитика",
            style = MaterialTheme.typography.headlineLarge,
            color = TextPrimary
        )

        Spacer(Modifier.height(16.dp))

        AnalyticsCard(title = "Категории") {
            categories.forEach { (category, sum) ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = category,
                        style = MaterialTheme.typography.bodyLarge,
                        color = TextSecondary
                    )
                    Text(
                        text = "$sum ₽",
                        style = MaterialTheme.typography.bodyLarge,
                        color = TextPrimary
                    )
                }
            }
        }

        Spacer(Modifier.height(30.dp))

        AnalyticsCard(title = "Самые дорогие подписки") {
            top.forEach {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = it.name,
                            style = MaterialTheme.typography.bodyLarge,
                            color = TextSecondary
                        )
                        Text(
                            text = "${it.price} ₽",
                            style = MaterialTheme.typography.bodyLarge,
                            color = TextPrimary
                        )
                    }
                    Text(
                        text = it.period,
                        style = MaterialTheme.typography.labelMedium,
                        color = TextSecondary,
                        modifier = Modifier.align(Alignment.End)
                    )
                }
            }
        }
    }
}

fun sumByCategory(subscriptions: List<Subscription>): Map<String, Int> =
    subscriptions
        .groupBy { it.category }
        .mapValues { (_, list) -> list.sumOf { it.price } }

fun topSubscriptions(
    subscriptions: List<Subscription>,
    limit: Int = 2
): List<Subscription> =
    subscriptions
        .sortedByDescending { it.price }
        .take(limit)