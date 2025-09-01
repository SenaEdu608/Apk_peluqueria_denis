package com.example.peluqueriadenis.utils;

// Para compatibilidad en todas las versiones de Android
public class Base64Helper {

    public static String encode(byte[] input) {
        // Siempre usar java.util.Base64 para pruebas unitarias
        return java.util.Base64.getEncoder().encodeToString(input);
    }

    public static byte[] decode(String input) {
        // Siempre usar java.util.Base64 para pruebas unitarias
        return java.util.Base64.getDecoder().decode(input);
    }
}