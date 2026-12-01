package com.example.cmqsalud

import com.example.cmqsalud.Model.ValidadorCmq
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {

    // 1. Caso válido: RUT con 8 dígitos, guion y dígito verificador
    @Test
    fun validarRut_formatoValido_retornaTrue() {
        val entrada = "21257883-5"
        val resultado = ValidadorCmq.esRutValido(entrada)
        assertTrue("El RUT $entrada debería ser aceptado", resultado)
    }

    // 2. Caso inválido: RUT sin guion o con longitud incorrecta
    @Test
    fun validarRut_formatoInvalido_retornaFalse() {
        assertFalse(ValidadorCmq.esRutValido("212578835"))
        assertFalse(ValidadorCmq.esRutValido("1234567-9"))
    }

    // 3. Caso de borde: RUT vacío, espacios en blanco o dígito verificador 'k' minúscula
    @Test
    fun validarRut_casosDeBorde_comportamientoEsperado() {
        assertFalse("Campo vacío debe fallar", ValidadorCmq.esRutValido(""))
        assertFalse("Solo espacios debe fallar", ValidadorCmq.esRutValido("   "))
        assertTrue("Dígito verificador k minúscula debe ser válido", ValidadorCmq.esRutValido("12345678-k"))
    }

    // 4. Formateo automático de RUT
    @Test
    fun formatearRut_nueveCaracteres_insertaGuionAntesDelUltimo() {
        val formateado = ValidadorCmq.formatearRut("21257883k")
        assertEquals("21257883-K", formateado)
    }

    // 5. Caso válido e inválido de contraseña según política de seguridad CMQ
    @Test
    fun validarContrasena_politicaSeguridad_validaCorrectamente() {
        assertTrue("Contraseña cumple longitud, mayúscula y símbolo", ValidadorCmq.esContrasenaSegura("Admin123*"))
        assertFalse("Falla sin mayúscula", ValidadorCmq.esContrasenaSegura("admin123*"))
        assertFalse("Falla sin carácter especial", ValidadorCmq.esContrasenaSegura("Admin1234"))
    }

    // 6. Caso de borde: longitud límite de contraseña (7 vs 8 caracteres)
    @Test
    fun validarContrasena_casoBordeLongitudLimite_retornaFalseCon7() {
        assertFalse("7 caracteres está justo bajo el límite", ValidadorCmq.esContrasenaSegura("Abc123*"))
        assertTrue("8 caracteres exactos cumple el mínimo", ValidadorCmq.esContrasenaSegura("Abcd123*"))
    }

    // 7. Validación de título de documento (mínimo 5 caracteres)
    @Test
    fun validarTituloDocumento_longitudMinima_validaCorrectamente() {
        assertTrue(ValidadorCmq.esTituloDocumentoValido("Certificado RCP"))
        assertFalse("Menos de 5 caracteres debe fallar", ValidadorCmq.esTituloDocumentoValido("RCP"))
        assertFalse("Espacios en blanco no cuentan como caracteres", ValidadorCmq.esTituloDocumentoValido("    "))
    }
}