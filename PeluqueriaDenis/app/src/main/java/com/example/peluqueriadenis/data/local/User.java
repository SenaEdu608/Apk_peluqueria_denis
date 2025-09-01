package com.example.peluqueriadenis.data.local;

// Clase modelo para representar un usuario
public class User {
    private final int id; // ID del usuario
    private final String nombre; // Nombre del usuario
    private final String correo; // Correo del usuario

    // Constructor
    public User(int id, String nombre, String correo) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
    }

    // Getters
    public int getId() { return id; } // Retorna el ID
    public String getNombre() { return nombre; } // Retorna el nombre
    public String getCorreo() { return correo; } // Retorna el correo
}