package com.example.camera_intent

import android.graphics.Bitmap
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.result.launch
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.camera_intent.ui.theme.Camera_intentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Camera_intentTheme {
                // Surface es un buen contenedor para el fondo de la app
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CameraAppScreen()
                }
            }
        }
    }
}

@Composable
fun CameraAppScreen(modifier: Modifier = Modifier) {
    // Estado para guardar el Bitmap de la imagen capturada.
    // Se inicializa en null porque al principio no hay imagen.
    var capturedImageBitmap by remember { mutableStateOf<Bitmap?>(null) }

    // Este es el "contrato" moderno para obtener un resultado de una actividad.
    // ActivityResultContracts.TakePicturePreview() inicia la cámara y devuelve
    // la imagen como un Bitmap (miniatura) en el callback.
    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        // Cuando el usuario toma una foto, el resultado (bitmap) llega aquí.
        // Actualizamos el estado, lo que hará que la UI se recomponga.
        capturedImageBitmap = bitmap
    }

    // --- Interfaz de Usuario (UI) ---
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Mostramos la imagen solo si `capturedImageBitmap` no es null.
        if (capturedImageBitmap != null) {
            Image(
                bitmap = capturedImageBitmap!!.asImageBitmap(),
                contentDescription = "Imagen Capturada",
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f) // Ocupa el espacio vertical disponible
            )
        } else {
            // Un texto que se muestra cuando no hay imagen
            Text(
                text = "Usa el botón para capturar una imagen.",
                modifier = Modifier.weight(1f)
            )
        }

        // Botón que lanza la cámara
        Button(
            onClick = {
                // Al hacer clic, se lanza el launcher de la cámara.
                // El parámetro `null` es requerido por este contrato, pero no se usa.
                cameraLauncher.launch()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Abrir Cámara")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CameraAppScreenPreview() {
    Camera_intentTheme {
        CameraAppScreen()
    }
}
