package com.anchelia.controlfacial

data class Visitante(
    val id: String,
    var nombre: String,
    var dni: String,
    var motivo: String,
    var fecha: String,
    var hora: String,
    var estado: EstadoVisitante = EstadoVisitante.PENDIENTE
)

enum class EstadoVisitante {
    PENDIENTE,
    ACCEDIO,
    EXPIRADO
}

// Datos estáticos de visitantes
object VisitantesData {
    val visitantes = mutableListOf<Visitante>()
}