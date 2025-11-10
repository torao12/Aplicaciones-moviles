package com.example.myapplicationexamen.Presentation.Views

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import com.example.myapplicationexamen.R

@Composable
fun ImageScreen(
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Pantalla de Imagen",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        // --- MARCADOR DE POSICIÓN DE LA IMAGEN ---
        // Reemplaza este Icon con el Composable Image de abajo
        Icon(
            imageVector = Icons.Default.PhotoCamera,
            contentDescription = "Marcador de Imagen",
            modifier = Modifier.size(150.dp),
            tint = MaterialTheme.colorScheme.secondary
        )
        // --- FIN DEL MARCADOR DE POSICIÓN ---

        Spacer(modifier = Modifier.height(24.dp))

        // --- INSTRUCCIONES ---
        // 1. Añade tu imagen (ej: `mi_foto.png`) a la carpeta `res/drawable`.
        // 2. Descomenta las importaciones de arriba.
        // 3. Comenta o borra el `Icon` de arriba.
        // 4. Descomenta el código `Image` de abajo:
        /*
        Image(
            painter = painterResource(id = R.drawable.mi_foto),
            contentDescription = "Descripción de mi foto",
            modifier = Modifier.size(150.dp)
        )
        */

        Text(
            text = "Sigue las instrucciones en los comentarios del código para añadir una imagen real.",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(vertical = 16.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Botón para volver
        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Volver al Dashboard")
        }
    }
}