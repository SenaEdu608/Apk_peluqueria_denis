package com.example.peluqueriadenis.utils;

import org.junit.Test;
import static org.junit.Assert.*;

public class PasswordValidatorTest {

    // Test para comprobar que contraseñas inválidas son rechazadas por el validador
    @Test
    public void passwordsInvalidas_fallan() {
        // Demasiado corta
        assertFalse(PasswordValidator.isValidPassword("123"));

        // Solo minúsculas, falta mayúscula, número y símbolo
        assertFalse(PasswordValidator.isValidPassword("abcdefghi"));

        // Solo mayúsculas, falta minúscula, número y símbolo
        assertFalse(PasswordValidator.isValidPassword("ABCDEFGH"));

        // Tiene mayúsculas y minúsculas, pero falta número y símbolo
        assertFalse(PasswordValidator.isValidPassword("Abcdefgh"));

        // Tiene mayúscula, minúsculas y números, pero falta símbolo
        assertFalse(PasswordValidator.isValidPassword("Abcdef12"));

        // Tiene mayúscula, minúsculas y símbolo, pero falta número
        assertFalse(PasswordValidator.isValidPassword("Abcdef!!"));
    }

    // Test para comprobar que una contraseña válida pasa la validación
    @Test
    public void passwordValida_pasa() {
        // Cumple todos los requisitos: mayúscula, minúscula, número, símbolo, longitud
        assertTrue(PasswordValidator.isValidPassword("Aa123456!"));
    }
}
