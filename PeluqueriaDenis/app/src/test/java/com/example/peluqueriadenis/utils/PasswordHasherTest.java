package com.example.peluqueriadenis.utils;

import org.junit.Test;
import static org.junit.Assert.*;

public class PasswordHasherTest {

    // Test para comprobar que createHashedPassword devuelve correctamente
    // un arreglo con 2 elementos: el salt y el hash (ambos no nulos ni vacíos)
    @Test
    public void createHashedPassword_devuelveSaltYHash() {
        String[] saltHash = PasswordHasher.createHashedPassword("Aa123456!");

        // Verifica que el arreglo no sea nulo
        assertNotNull(saltHash);

        // Verifica que el arreglo tenga exactamente 2 posiciones
        assertEquals(2, saltHash.length);

        // Verifica que el salt (posición 0) no sea nulo
        assertNotNull(saltHash[0]);

        // Verifica que el hash (posición 1) no sea nulo
        assertNotNull(saltHash[1]);

        // Verifica que ni el salt ni el hash estén vacíos
        assertFalse(saltHash[0].isEmpty());
        assertFalse(saltHash[1].isEmpty());
    }

    // Test para comprobar que una contraseña correcta se valida bien
    @Test
    public void verifyPassword_trueConPasswordCorrecta() {
        String password = "Aa123456!";

        // Genera salt y hash a partir de la contraseña
        String[] saltHash = PasswordHasher.createHashedPassword(password);

        // Verifica que al introducir la contraseña original devuelva true
        assertTrue(PasswordHasher.verifyPassword(password, saltHash[0], saltHash[1]));
    }

    // Test para comprobar que una contraseña incorrecta no pasa la verificación
    @Test
    public void verifyPassword_falseConPasswordIncorrecta() {
        // Genera salt y hash de la contraseña original
        String[] saltHash = PasswordHasher.createHashedPassword("Aa123456!");

        // Verifica que al introducir una contraseña distinta devuelva false
        assertFalse(PasswordHasher.verifyPassword("Otra123!", saltHash[0], saltHash[1]));
    }
}

