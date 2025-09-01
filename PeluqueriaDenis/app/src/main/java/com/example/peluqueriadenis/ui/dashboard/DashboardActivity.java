package com.example.peluqueriadenis.ui.dashboard;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.peluqueriadenis.R;
import com.example.peluqueriadenis.ui.auth.LoginActivity;
import com.example.peluqueriadenis.utils.SessionManager; // Utilidad para manejar sesiones

// Activity principal después del login (Dashboard)
public class DashboardActivity extends AppCompatActivity {
    TextView tvBienvenida; // TextView para mensaje de bienvenida
    Button btnCerrarSesion; // Botón para cerrar sesión
    SessionManager session; // Manager de sesión

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard); // Establece el layout

        // Inicializar vistas
        tvBienvenida = findViewById(R.id.tvBienvenida);
        btnCerrarSesion = findViewById(R.id.btnCerrarSesion);
        session = new SessionManager(this); // Inicializar SessionManager

        // Obtener el nombre del usuario desde SessionManager
        String nombreUsuario = session.obtenerNombreUsuario();

        // Crear el texto de bienvenida con el nombre centrado
        String bienvenidaTexto = "Bienvenido a Peluquería Denis\n\n" + nombreUsuario;
        tvBienvenida.setText(bienvenidaTexto); // Establecer texto de bienvenida

        // Listener para cerrar sesión
        btnCerrarSesion.setOnClickListener(v -> {
            session.cerrarSesion(); // Cerrar sesión
            startActivity(new Intent(this, LoginActivity.class)); // Volver al login
            finish(); // Finalizar esta activity
        });
    }
}