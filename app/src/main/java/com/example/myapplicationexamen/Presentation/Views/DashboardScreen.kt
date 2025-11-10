package com.example.myapplicationexamen.Presentation.Views

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DashboardScreen(
    onNavigateToTheme: () -> Unit,
    onNavigateToForm: () -> Unit,
    onNavigateToImage: () -> Unit // <-- 1. Parámetro para la navegación
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp), // Un padding generoso para centrar el contenido
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center // Centra los botones verticalmente
    ) {
        Text(
            text = "Dashboard Principal",
            style = MaterialTheme.typography.headlineLarge, // Usa un estilo de título grande
            color = MaterialTheme.colorScheme.primary, // Usa el color primario del tema
            modifier = Modifier.padding(bottom = 32.dp) // Espacio extra debajo del título
        )

        // Botón para configurar el tema
        Button(
            onClick = onNavigateToTheme,
            modifier = Modifier
                .fillMaxWidth() // El botón ocupa todo el ancho
                .padding(vertical = 8.dp), // Espacio vertical entre botones
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary // Botón con color primario
            )
        ) {
            Text("Configurar Tema")
        }

        // Botón para el formulario
        Button(
            onClick = onNavigateToForm,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.secondary // Botón con color secundario
            )
        ) {
            Text("Formulario de Datos")
        }

        // --- 2. BOTÓN CORREGIDO ---
        // Este es el botón para la imagen.
        // Solo llama a 'onNavigateToImage' y usa el color terciario.
        // Se eliminó la lógica de 'route =' y 'composable' que estaba aquí por error.
        Button(
            onClick = onNavigateToImage, // Llama a la nueva navegación
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp), // Añadido padding para consistencia
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.tertiary
            )
        ) {
            Text("Ver Imagen")
        }
    }
}