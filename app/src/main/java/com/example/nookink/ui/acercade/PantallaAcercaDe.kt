package com.example.nookink.ui.acercade

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.nookink.ui.theme.AppBibliotecaTheme

@Composable
fun PantallaAcercaDe(onVolver: () -> Unit) {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        contentColor = MaterialTheme.colorScheme.onBackground
    ) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Nook & Ink", style = MaterialTheme.typography.headlineMedium)
            Text("Versión 1.3", style = MaterialTheme.typography.bodyLarge)
            Text(
                "Una biblioteca personal: estantería, detalle y gestión de libros.",
                style = MaterialTheme.typography.bodyLarge
            )
            OutlinedButton(onClick = onVolver) { Text("Volver") }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PantallaAcercaDePreview() {
    AppBibliotecaTheme { PantallaAcercaDe(onVolver = {}) }
}