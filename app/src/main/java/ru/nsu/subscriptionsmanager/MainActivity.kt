package ru.nsu.subscriptionsmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import ru.nsu.subscriptionsmanager.data.Subscription
import ru.nsu.subscriptionsmanager.data.SubscriptionsState
import ru.nsu.subscriptionsmanager.ui.components.BottomBar
import ru.nsu.subscriptionsmanager.ui.screens.AddSubscriptionScreen
import ru.nsu.subscriptionsmanager.ui.screens.AnalyticsScreen
import ru.nsu.subscriptionsmanager.ui.screens.HomeScreen
import ru.nsu.subscriptionsmanager.ui.screens.SubscriptionDetailsScreen
import ru.nsu.subscriptionsmanager.ui.theme.SubscriptionsmanagerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SubscriptionsmanagerTheme {
                SubscriptionsmanagerApp()
            }
        }
    }
}

@PreviewScreenSizes
@Composable
fun SubscriptionsmanagerApp() {
    val state = remember { SubscriptionsState() }
    var screen by remember { mutableStateOf<Screen>(Screen.Home) }

    Scaffold(
        bottomBar = {
            if (screen is Screen.Home || screen is Screen.Analytics) {
                BottomBar(
                    current = screen,
                    onSelect = { screen = it }
                )
            }
        }
    ) { innerPadding ->
        when (val current = screen) {
            Screen.Home ->
                HomeScreen(
                    subscriptions = state.subscriptions,
                    onOpenDetails = { id -> screen = Screen.Details(id) },
                    onAdd = { screen = Screen.Add },
                    modifier = Modifier.padding(innerPadding)
                )

            is Screen.Details ->
                SubscriptionDetailsScreen(
                    subscription = state.getById(current.id),
                    onDelete = {
                        screen = Screen.Home
                        state.removeById(current.id)
                    },
                    onBack = { screen = Screen.Home },
                    modifier = Modifier.padding(innerPadding)
                )

            Screen.Add ->
                AddSubscriptionScreen(
                    onAdd = { subscription ->
                        state.add(subscription)
                    },
                    onBack = { screen = Screen.Home },
                    modifier = Modifier.padding(innerPadding)
                )

            Screen.Analytics ->
                AnalyticsScreen(
                    state.subscriptions,
                    modifier = Modifier.padding(innerPadding)
                )
        }
    }
}

sealed interface Screen {
    data object Home : Screen
    data class Details(val id: Int) : Screen
    data object Add : Screen
    data object Analytics : Screen
}