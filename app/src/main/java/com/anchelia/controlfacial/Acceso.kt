package com.anchelia.controlfacial

data class Acceso(
    val fecha: String,
    val hora: String,
    val permitido: Boolean,
    val fotoResId: Int
)