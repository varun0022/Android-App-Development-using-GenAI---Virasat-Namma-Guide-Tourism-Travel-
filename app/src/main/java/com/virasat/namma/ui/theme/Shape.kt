package com.virasat.namma.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

val Shapes = Shapes(
    small = RoundedCornerShape(4.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(24.dp)
)

// Dravidian Architecture inspired shape (Arched)
val ArchedShape = RoundedCornerShape(
    topStart = 40.dp,
    topEnd = 40.dp,
    bottomStart = 8.dp,
    bottomEnd = 8.dp
)
