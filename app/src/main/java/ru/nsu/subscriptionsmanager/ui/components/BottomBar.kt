package ru.nsu.subscriptionsmanager.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import ru.nsu.subscriptionsmanager.Screen
import ru.nsu.subscriptionsmanager.ui.theme.Background
import ru.nsu.subscriptionsmanager.ui.theme.Primary
import ru.nsu.subscriptionsmanager.ui.theme.TextPrimary

@Composable
fun BottomBar(
    current: Screen,
    onSelect: (Screen) -> Unit
) {
    NavigationBar(
        containerColor = Background
    ) {
        NavigationBarItem(
            selected = current is Screen.Home,
            onClick = { onSelect(Screen.Home) },
            icon = { Icon(Icons.Default.Home, null) },
            label = { Text("Главная") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Primary,
                selectedTextColor = Primary,
                unselectedIconColor = TextPrimary,
                unselectedTextColor = TextPrimary,
                indicatorColor = Color.Transparent
            )
        )

        NavigationBarItem(
            selected = current is Screen.Analytics,
            onClick = { onSelect(Screen.Analytics) },
            icon = { Icon(Icons.Default.AccountBox, null) },
            label = { Text("Аналитика") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = Primary,
                selectedTextColor = Primary,
                unselectedIconColor = TextPrimary,
                unselectedTextColor = TextPrimary,
                indicatorColor = Color.Transparent
            )
        )
    }
}