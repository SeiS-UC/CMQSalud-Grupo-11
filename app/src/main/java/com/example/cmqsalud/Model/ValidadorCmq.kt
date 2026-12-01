package com.example.cmqsalud.Model

object ValidadorCmq {

    fun formatearRut(input: String): String {
        val limpio = input.filter { it.isDigit() || it.equals('k', ignoreCase = true) }
            .uppercase()
            .take(9)

        return if (limpio.length == 9) {
            limpio.substring(0, 8) + "-" + limpio.last()
        } else {
            limpio
        }
    }

    fun validarRut(rut: String): String? {
        val regexRut = Regex("^[0-9]{8}-[0-9kK]$")
        return when {
            rut.isBlank() -> "El RUT es obligatorio"
            !regexRut.matches(rut.trim()) -> "Formato inválido. Ingrese los 9 dígitos (Ej: 12345678-9)"
            else -> null
        }
    }

    fun esRutValido(rut: String): Boolean = validarRut(rut) == null

    fun validarContrasena(contrasena: String): String? {
        val tieneEspecial = contrasena.any { !it.isLetterOrDigit() && !it.isWhitespace() }
        return when {
            contrasena.isBlank() -> "La contraseña es obligatoria"
            contrasena.length < 8 -> "Debe tener al menos 8 caracteres"
            !contrasena.any { it.isUpperCase() } -> "Debe incluir al menos una letra mayúscula"
            !tieneEspecial -> "Debe incluir al menos un carácter especial (*, @, #, ., -)"
            else -> null
        }
    }

    fun esContrasenaSegura(contrasena: String): Boolean = validarContrasena(contrasena) == null

    fun validarTituloDocumento(titulo: String): String? {
        return if (titulo.isBlank() || titulo.trim().length < 5) {
            "Especifique un título válido (mínimo 5 caracteres)"
        } else {
            null
        }
    }

    fun esTituloDocumentoValido(titulo: String): Boolean = validarTituloDocumento(titulo) == null
}