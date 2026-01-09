package ru.nsu.subscriptionsmanager.data

import androidx.compose.runtime.Stable
import androidx.compose.runtime.mutableStateListOf

@Stable
class SubscriptionsState {
    private val _subscriptions = mutableStateListOf(
        Subscription(
            id = 1,
            name = "ChatGPT",
            price = 1999,
            nextDate = "20.01.2026",
            period = "Ежемесячно",
            category = "Нейросети",
            history = listOf(
                SubscriptionHistoryItem(
                    date = "20 декабря 2025",
                    amount = 1999
                ),
                SubscriptionHistoryItem(
                    date = "20 ноября 2025",
                    amount = 1999
                ),
                SubscriptionHistoryItem(
                    date = "20 октября 2025",
                    amount = 1999
                )
            )
        ),
        Subscription(
            id = 2,
            name = "Яндекс Плюс",
            price = 499,
            nextDate = "10.01.2027",
            period = "Ежемесячно",
            category = "Стриминги",
            history = listOf(
                SubscriptionHistoryItem(
                    date = "10 декабря 2025",
                    amount = 499
                ),
                SubscriptionHistoryItem(
                    date = "10 ноября 2025",
                    amount = 499
                ),
                SubscriptionHistoryItem(
                    date = "10 октября 2025",
                    amount = 499
                )
            )
        )
    )
    val subscriptions: List<Subscription> = _subscriptions

    fun add(subscription: Subscription) {
        _subscriptions.add(subscription)
    }

    fun removeById(id: Int) {
        _subscriptions.removeAll { it.id == id }
    }

    fun getById(id: Int): Subscription? =
        _subscriptions.find { it.id == id }
}