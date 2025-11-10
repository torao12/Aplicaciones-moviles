package com.example.myapplicationexamen.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

// Define las formas para los componentes
val AppShapes = Shapes(
    small = RoundedCornerShape(4.dp),      // Para componentes pequeños como chips
    medium = RoundedCornerShape(12.dp),    // Para botones y campos de texto
    large = RoundedCornerShape(24.dp)      // Para superficies más grandes como tarjetas
)
