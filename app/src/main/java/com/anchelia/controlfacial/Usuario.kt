package com.anchelia.controlfacial

data class Usuario(
    var nombreCompleto: String,
    var dni: String,
    var correo: String,
    var numeroCasa: String,
    var fotoPerfilResId: Int = R.drawable.ic_profile_placeholder
)

// Datos estáticos del usuario
object UsuarioData {
    var usuario = Usuario(
        nombreCompleto = "María Cardenas Huapaya",
        dni = "12345678",
        correo = "maria_cardenas@gmail.com",
        numeroCasa = "Dpto. 304 - Torre B"
    )
}