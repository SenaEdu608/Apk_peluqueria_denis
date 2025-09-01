package com.example.peluqueriadenis.utils;

import android.content.Context;
import android.content.SharedPreferences;

// Utilidad para manejar la sesión del usuario usando SharedPreferences
public class SessionManager {
    private static final String PREF_NAME = "UserSession";
    private static final String KEY_USER_NAME = "usuario_nombre";

    private final SharedPreferences prefs;
    private final SharedPreferences.Editor editor;

    // Constructor
    public SessionManager(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = prefs.edit();
    }

    // Guardar sesión del usuario
    public void guardarSesion(String nombre) {
        editor.putString(KEY_USER_NAME, nombre);
        editor.apply();
    }

    // Obtener nombre del usuario de la sesión
    public String obtenerNombreUsuario() {
        return prefs.getString(KEY_USER_NAME, "Usuario");
    }

    // Cerrar sesión (limpiar todas las preferencias)
    public void cerrarSesion() {
        editor.clear();
        editor.apply();
    }
}
