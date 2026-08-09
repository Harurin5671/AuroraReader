package com.crowns.app.aurorareader.feature.library

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LibraryScreen(
    onNavigateToReader: (String) -> Unit,
    onNavigateToSettings: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(text = "Aurora Library", style = MaterialTheme.typography.headlineMedium)
        Button(onClick = { onNavigateToReader("book-123") }) {
            Text("Abrir Libro Test (ID: 123)")
        }
        Button(onClick = onNavigateToSettings) {
            Text("Ir a Configuración")
        }
    }
}
