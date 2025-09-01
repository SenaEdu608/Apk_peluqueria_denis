package com.example.peluqueriadenis.utils;

import java.util.regex.Pattern;

// Utilidad para validar contraseñas según requisitos específicos
public class PasswordValidator {

    // Patrón más flexible que acepta más caracteres especiales
    // Expresión regular que valida: mínimo 8 caracteres, al menos una minúscula, una mayúscula, un número y un carácter especial
    private static final String PASSWORD_PATTERN =
            "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?]).{8,}$";

    private static final Pattern pattern = Pattern.compile(PASSWORD_PATTERN); // Compilar patrón

    // Validar si la contraseña cumple con el patrón
    public static boolean isValidPassword(String password) {
        return pattern.matcher(password).matches(); // Verificar coincidencia
    }

    // Obtener texto de requisitos de contraseña
    public static String getPasswordRequirements() {
        return "La contraseña debe tener:\n" +
                "- Mínimo 8 caracteres\n" +
                "- Al menos una letra mayúscula\n" +
                "- Al menos una letra minúscula\n" +
                "- Al menos un número\n" +
                "- Al menos un carácter especial (!@#$%^&*()_+-=[]{};':\"|,.<>/?)";
    }
}