package com.example.peluqueriadenis.utils;

import android.content.Context;
import android.content.SharedPreferences;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class SessionManagerTest {

    // Variables simuladas (mock) para pruebas unitarias
    private SessionManager sessionManager;
    private Context mockContext;
    private SharedPreferences prefs;
    private SharedPreferences.Editor editor;

    // Se ejecuta antes de cada test
    @Before
    public void setUp() {
        // Crear mocks de Context y SharedPreferences
        mockContext = mock(Context.class);
        prefs = mock(SharedPreferences.class);
        editor = mock(SharedPreferences.Editor.class);

        // Configurar el comportamiento esperado de los mocks
        when(mockContext.getSharedPreferences("UserSession", Context.MODE_PRIVATE))
                .thenReturn(prefs);
        when(prefs.edit()).thenReturn(editor);
        when(editor.putString(anyString(), anyString())).thenReturn(editor);
        when(editor.clear()).thenReturn(editor);

        // Inicializar el SessionManager con el contexto simulado
        sessionManager = new SessionManager(mockContext);
    }

    // Test para verificar que se guarda y se obtiene correctamente el nombre de usuario
    @Test
    public void guardarYObtenerNombreUsuario_funciona() {
        // Simulamos que SharedPreferences devuelve "Pepe" cuando se consulta
        when(prefs.getString("usuario_nombre", "Usuario")).thenReturn("Pepe");

        // Guardamos el nombre en la sesión
        sessionManager.guardarSesion("Pepe");

        // Obtenemos el nombre de la sesión
        String nombre = sessionManager.obtenerNombreUsuario();

        // Comprobamos que el nombre es el esperado
        assertEquals("Pepe", nombre);

        // Verificamos que se llamó a putString y apply en el editor
        verify(editor).putString("usuario_nombre", "Pepe");
        verify(editor, atLeastOnce()).apply();
    }

    // Test para verificar que si no hay usuario guardado, se devuelve "Usuario" por defecto
    @Test
    public void obtenerNombreUsuario_devuelveUsuarioPorDefecto() {
        // Simulamos que SharedPreferences devuelve "Usuario"
        when(prefs.getString("usuario_nombre", "Usuario")).thenReturn("Usuario");

        // Comprobamos que se devuelve el valor por defecto
        assertEquals("Usuario", sessionManager.obtenerNombreUsuario());
    }

    // Test para comprobar que cerrar sesión borra todos los datos
    @Test
    public void cerrarSesion_borraTodo() {
        // Llamamos al método de cerrar sesión
        sessionManager.cerrarSesion();

        // Verificamos que se llamó a clear() y a apply()
        verify(editor).clear();
        verify(editor, atLeastOnce()).apply();
    }
}
