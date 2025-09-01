package com.example.peluqueriadenis.data.local;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

// Clase helper para manejar la base de datos SQLite
public class DBHelper extends SQLiteOpenHelper {
    public static final String DB_NAME = "peluqueria.db"; // Nombre de la base de datos
    public static final int DB_VERSION = 3;  // ¡Cambiado a 3 para forzar recreación! // Versión de la base de datos

    // Constructor
    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION); // Llama al constructor de la clase padre
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Crear tabla limpia SOLO con los campos correctos
        // Ejecuta SQL para crear la tabla de usuarios
        db.execSQL("CREATE TABLE usuarios (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " + // ID autoincremental
                "nombre TEXT, " + // Nombre del usuario
                "correo TEXT UNIQUE, " + // Correo único del usuario
                "password_salt TEXT, " +   // Solo salt // Salt para el hash de contraseña
                "password_hash TEXT)");    // Solo hash // Hash de la contraseña
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Eliminar tabla existente y recrearla limpia
        // Ejecuta SQL para eliminar la tabla si existe
        db.execSQL("DROP TABLE IF EXISTS usuarios");
        onCreate(db); // Vuelve a crear la tabla
    }
}