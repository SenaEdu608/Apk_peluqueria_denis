package com.example.peluqueriadenis.ui.auth;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.example.peluqueriadenis.R;
import com.example.peluqueriadenis.data.local.DBHelper;
import com.example.peluqueriadenis.utils.PasswordHasher; // Utilidad para hashear contraseñas
import com.example.peluqueriadenis.utils.PasswordValidator; // Utilidad para validar contraseñas

// Activity para registrar nuevos usuarios
public class RegisterActivity extends AppCompatActivity {
    EditText etNombre, etCorreo, etPassword, etConfirmarPassword; // Campos de registro
    TextView tvRequisitosPassword; // TextView para mostrar requisitos de contraseña
    Button btnRegistrar; // Botón de registro
    DBHelper dbHelper; // Helper de base de datos

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register); // Establece el layout

        // Inicializar vistas
        etNombre = findViewById(R.id.etNombre);
        etCorreo = findViewById(R.id.etCorreo);
        etPassword = findViewById(R.id.etPassword);
        etConfirmarPassword = findViewById(R.id.etConfirmarPassword);
        tvRequisitosPassword = findViewById(R.id.tvRequisitosPassword);
        btnRegistrar = findViewById(R.id.btnRegistrar);

        dbHelper = new DBHelper(this); // Inicializar DBHelper

        // Mostrar requisitos de contraseña
        tvRequisitosPassword.setText(PasswordValidator.getPasswordRequirements());

        // Listener para validar contraseña en tiempo real
        etPassword.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {} // Antes de cambiar texto

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {} // Durante cambio de texto

            @Override
            public void afterTextChanged(Editable s) { // Después de cambiar texto
                String password = s.toString();
                if (password.isEmpty()) {
                    // Si está vacío, mostrar requisitos en gris
                    tvRequisitosPassword.setTextColor(ContextCompat.getColor(RegisterActivity.this, android.R.color.darker_gray));
                    tvRequisitosPassword.setText(PasswordValidator.getPasswordRequirements());
                } else {
                    boolean isValid = PasswordValidator.isValidPassword(password); // Validar contraseña
                    if (isValid) {
                        // Si es válida, mostrar en verde
                        tvRequisitosPassword.setTextColor(ContextCompat.getColor(RegisterActivity.this, android.R.color.holo_green_dark));
                        tvRequisitosPassword.setText(R.string.password_valida);
                    } else {
                        // Si no es válida, mostrar en rojo y requisitos faltantes
                        tvRequisitosPassword.setTextColor(ContextCompat.getColor(RegisterActivity.this, android.R.color.holo_red_dark));
                        // Muestra qué requisitos faltan
                        tvRequisitosPassword.setText(getMissingRequirements(password));
                    }
                }
            }
        });

        // Listener para el botón de registro
        btnRegistrar.setOnClickListener(v -> {
            String nombre = etNombre.getText().toString(); // Obtener nombre
            String correo = etCorreo.getText().toString(); // Obtener correo
            String password = etPassword.getText().toString(); // Obtener contraseña
            String confirmarPassword = etConfirmarPassword.getText().toString(); // Obtener confirmación

            // Validar campos vacíos
            if (nombre.isEmpty() || correo.isEmpty() || password.isEmpty() || confirmarPassword.isEmpty()) {
                Toast.makeText(this, R.string.complete_campos, Toast.LENGTH_SHORT).show();
                return;
            }

            // Validar que la contraseña cumpla con los requisitos
            if (!PasswordValidator.isValidPassword(password)) {
                // Mostrar requisitos específicos que faltan
                String missingReqs = getMissingRequirements(password);
                Toast.makeText(this, "Contraseña inválida. " + missingReqs, Toast.LENGTH_LONG).show();
                return;
            }

            // Validar que las contraseñas coincidan
            if (!password.equals(confirmarPassword)) {
                Toast.makeText(this, R.string.password_no_coincide, Toast.LENGTH_SHORT).show();
                return;
            }

            // Generar salt y hash de la contraseña
            String[] saltAndHash = PasswordHasher.createHashedPassword(password);
            String salt = saltAndHash[0]; // Obtener salt
            String hash = saltAndHash[1]; // Obtener hash

            SQLiteDatabase db = dbHelper.getWritableDatabase(); // Obtener base de datos writable
            ContentValues values = new ContentValues(); // Valores a insertar
            values.put("nombre", nombre);
            values.put("correo", correo);
            values.put("password_salt", salt);
            values.put("password_hash", hash);

            try {
                long result = db.insert("usuarios", null, values); // Insertar usuario
                if (result != -1) {
                    Toast.makeText(this, R.string.usuario_registrado, Toast.LENGTH_SHORT).show();
                    finish(); // Volver al login
                } else {
                    Toast.makeText(this, R.string.error_registro, Toast.LENGTH_SHORT).show();
                }
            } catch (Exception e) {
                Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            } finally {
                db.close(); // Cerrar base de datos
            }
        });
    }

    // Método helper para mostrar qué requisitos faltan
    private String getMissingRequirements(String password) {
        StringBuilder missing = new StringBuilder("Faltan:\n"); // StringBuilder para construir mensaje

        // Verificar cada requisito
        if (password.length() < 8) {
            missing.append("- Mínimo 8 caracteres\n");
        }
        if (!password.matches(".*[a-z].*")) {
            missing.append("- Una minúscula\n");
        }
        if (!password.matches(".*[A-Z].*")) {
            missing.append("- Una mayúscula\n");
        }
        if (!password.matches(".*\\d.*")) {
            missing.append("- Un número\n");
        }
        if (!password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?].*")) {
            missing.append("- Un carácter especial\n");
        }

        // Si no falta nada (no debería pasar si isValidPassword es false)
        if (missing.toString().equals("Faltan:\n")) {
            return "Contraseña inválida. Verifique los requisitos.";
        }

        return missing.toString(); // Retornar mensaje de requisitos faltantes
    }
}