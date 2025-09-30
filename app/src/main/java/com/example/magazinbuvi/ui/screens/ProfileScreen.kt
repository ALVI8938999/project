package com.example.magazinbuvi.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.magazinbuvi.ui.state.ProfileUiState
import kotlinx.coroutines.delay

@Composable
fun ProfileScreen(
    state: ProfileUiState,
    message: String?,
    onMessageShown: () -> Unit,
    onSave: (String, String, String) -> Unit,
    onLogout: () -> Unit,
    onOpenAdmin: (() -> Unit)? = null
) {
    val user = state.user
    var name by remember(user?.name) { mutableStateOf(user?.name.orEmpty()) }
    var phone by remember(user?.phone) { mutableStateOf(user?.phone.orEmpty()) }
    var address by remember(user?.address) { mutableStateOf(user?.address.orEmpty()) }

    Column(
        modifier = Modifier
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Профиль",
            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold)
        )

        if (user == null) {
            Text("Авторизуйтесь, чтобы управлять профилем")
            return
        }

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Имя") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = phone,
            onValueChange = { phone = it },
            label = { Text("Телефон") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = address,
            onValueChange = { address = it },
            label = { Text("Адрес доставки") },
            modifier = Modifier.fillMaxWidth(),
            maxLines = 3
        )

        if (!message.isNullOrBlank()) {
            LaunchedEffect(message) {
                delay(2400)
                onMessageShown()
            }
            Text(
                text = message,
                color = if (message.contains("ошиб", ignoreCase = true)) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
            )
        }

        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(onClick = { onSave(name, phone, address) }) {
                    Text("Сохранить")
                }
                TextButton(onClick = onLogout) {
                    Text("Выйти")
                }
            }
            if (user.isAdmin && onOpenAdmin != null) {
                Button(onClick = onOpenAdmin, modifier = Modifier.fillMaxWidth()) {
                    Text("Открыть админ-панель")
                }
            }
        }
    }
}
