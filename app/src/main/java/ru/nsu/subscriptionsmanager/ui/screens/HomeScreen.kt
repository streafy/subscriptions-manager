package ru.nsu.subscriptionsmanager.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import ru.nsu.subscriptionsmanager.data.Subscription
import ru.nsu.subscriptionsmanager.ui.components.SubscriptionCard
import ru.nsu.subscriptionsmanager.ui.theme.Background
import ru.nsu.subscriptionsmanager.ui.theme.Primary
import ru.nsu.subscriptionsmanager.ui.theme.TextPrimary
import ru.nsu.subscriptionsmanager.ui.theme.TextSecondary

@Composable
fun HomeScreen(
    subscriptions: List<Subscription>,
    onOpenDetails: (Int) -> Unit,
    onAdd: () -> Unit,
    modifier: Modifier = Modifier
) {
    val total = subscriptions.sumOf { it.price }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text(
                "Мои подписки",
                style = MaterialTheme.typography.headlineLarge
            )
            Spacer(Modifier.height(30.dp))
            Card(
                modifier = Modifier
                    .fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(4.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Background
                )
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text(
                        "Всего в месяц",
                        style = MaterialTheme.typography.labelMedium,
                        color = TextSecondary
                    )
                    Spacer(Modifier.height(25.dp))
                    Text(
                        "$total Р",
                        style = MaterialTheme.typography.headlineLarge,
                        color = TextPrimary
                    )
                }
            }
            Spacer(Modifier.height(20.dp))
            subscriptions.forEach { subscription ->
                SubscriptionCard(
                    subscription = subscription,
                    onClick = { onOpenDetails(subscription.id) }
                )
                Spacer(Modifier.height(12.dp))
            }
        }
        FloatingActionButton(
            onClick = onAdd,
            shape = CircleShape,
            containerColor = Primary,
            contentColor = Color.White,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Icon(Icons.Filled.Add, null)
        }
    }
}