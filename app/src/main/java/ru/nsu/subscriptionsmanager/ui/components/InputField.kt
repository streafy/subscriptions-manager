package ru.nsu.subscriptionsmanager.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import ru.nsu.subscriptionsmanager.ui.theme.TextPrimary

@Composable
fun InputField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    type: InputType = InputType.Text
) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            color = TextPrimary
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = value,
            onValueChange = { newValue ->
                when (type) {
                    InputType.Text ->
                        onValueChange(newValue)

                    InputType.Number ->
                        if (newValue.all { it.isDigit() }) {
                            onValueChange(newValue)
                        }

                    InputType.Date -> {
                        val digits = newValue.filter { it.isDigit() }

                        if (digits.length <= 8) {
                            onValueChange(formatDate(digits))
                        }
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            textStyle = MaterialTheme.typography.bodyLarge.copy(
                color = TextPrimary
            ),
            singleLine = true,
            shape = RoundedCornerShape(8.dp),
            keyboardOptions = KeyboardOptions(
                keyboardType = when (type) {
                    InputType.Number,
                    InputType.Date -> KeyboardType.Text
                    InputType.Text -> KeyboardType.Text
                }
            )
        )

        Spacer(Modifier.height(12.dp))
    }
}

enum class InputType {
    Text,
    Number,
    Date
}

fun formatDate(digits: String): String =
    buildString {
        digits.forEachIndexed { index, c ->
            append(c)
            if (index == 1 || index == 3) append('.')
        }
    }

