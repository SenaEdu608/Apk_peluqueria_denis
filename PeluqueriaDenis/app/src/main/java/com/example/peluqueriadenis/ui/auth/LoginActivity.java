package com.example.peluqueriadenis.ui.auth;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.peluqueriadenis.R;
import com.example.peluqueriadenis.data.local.DBHelper;
import com.example.peluqueriadenis.data.local.User;
import com.example.peluqueriadenis.ui.dashboard.DashboardActivity;
import com.example.peluqueriadenis.utils.PasswordHasher; // ← Este import es crucial // Utilidad para hashear contraseñas
import com.example.peluqueriadenis.utils.SessionManager; // Utilidad para manejar sesiones

// Activity para el inicio de sesión de usuarios
public class LoginActivity extends AppCompatActivity {
    EditText etCorreo, etPassword; // Campos de texto para correo y contraseña
    Button btnLogin, btnIrRegistro; // Botones para login y registro
    DBHelper dbHelper; // Helper de base de datos
    SessionManager session; // Manager de sesión

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login); // Establece el layout

        // Inicializar vistas
        etCorreo = findViewById(R.id.etCorreo);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnIrRegistro = findViewById(R.id.btnIrRegistro);

        // Inicializar helpers
        dbHelper = new DBHelper(this);
        session = new SessionManager(this);

        // Listener para el botón de login
        btnLogin.setOnClickListener(v -> {
            String correo = etCorreo.getText().toString(); // Obtener correo
            String password = etPassword.getText().toString(); // Obtener contraseña

            // Validar que los campos no estén vacíos
            if (correo.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, R.string.complete_campos, Toast.LENGTH_SHORT).show();
                return;
            }

            SQLiteDatabase db = dbHelper.getReadableDatabase(); // Obtener base de datos readable
            // Consultar usuario por correo
            Cursor cursor = db.rawQuery(
                    "SELECT * FROM usuarios WHERE correo=?",
                    new String[]{correo});

            // Si se encuentra el usuario
            if (cursor.moveToFirst()) {
                // Obtener salt y hash almacenados
                String storedSalt = cursor.getString(cursor.getColumnIndexOrThrow("password_salt"));
                String storedHash = cursor.getString(cursor.getColumnIndexOrThrow("password_hash"));

                // Verificar contraseña
                if (PasswordHasher.verifyPassword(password, storedSalt, storedHash)) {
                    // Crear objeto User SIN campo password
                    User usuario = new User(
                            cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                            cursor.getString(cursor.getColumnIndexOrThrow("nombre")),
                            cursor.getString(cursor.getColumnIndexOrThrow("correo"))
                    );

                    session.guardarSesion(usuario.getNombre()); // Guardar sesión
                    Toast.makeText(this, R.string.login_correcto, Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(this, DashboardActivity.class)); // Ir al dashboard
                    finish(); // Finalizar esta activity
                } else {
                    Toast.makeText(this, R.string.credenciales_invalidas, Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, R.string.credenciales_invalidas, Toast.LENGTH_SHORT).show();
            }
            cursor.close(); // Cerrar cursor
            db.close(); // Cerrar base de datos
        });

        // Listener para ir al registro
        btnIrRegistro.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));
    }
}