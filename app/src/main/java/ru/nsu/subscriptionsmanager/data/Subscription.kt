package ru.nsu.subscriptionsmanager.data

data class Subscription(
    val id: Int,
    val name: String,
    val price: Int,
    val nextDate: String,
    val period: String,
    val category: String,
    val history: List<SubscriptionHistoryItem>
)

data class SubscriptionHistoryItem(
    val date: String,
    val amount: Int,
)