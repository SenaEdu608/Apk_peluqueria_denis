package com.example.peluqueriadenis;

import android.app.Application;
import com.example.peluqueriadenis.utils.SessionManager; // Utilidad para manejar sesiones

// Clase Application personalizada para mantener estado global de la aplicación
public class MyApplication extends Application {

    private static MyApplication instance; // Instancia única de la aplicación
    private SessionManager sessionManager; // Manager de sesión global

    @Override
    public void onCreate() {
        super.onCreate();

        // Inicializar instancia global
        instance = this;

        // Inicializar SessionManager
        sessionManager = new SessionManager(getApplicationContext());
    }

    // Obtener instancia de la aplicación
    public static MyApplication getInstance() {
        return instance;
    }

    // Obtener SessionManager global
    public SessionManager getSessionManager() {
        return sessionManager;
    }
}