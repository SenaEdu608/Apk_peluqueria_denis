package com.example.peluqueriadenis.utils;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;

public class PasswordHasher {

    public static String[] createHashedPassword(String password) {
        try {
            // Generar salt
            SecureRandom sr = new SecureRandom();
            byte[] salt = new byte[16];
            sr.nextBytes(salt);

            // Hash simple para testing (SHA-256)
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update(salt);
            byte[] hash = md.digest(password.getBytes("UTF-8"));

            String saltBase64 = Base64Helper.encode(salt);
            String hashBase64 = Base64Helper.encode(hash);

            return new String[]{saltBase64, hashBase64};
        } catch (Exception e) {
            e.printStackTrace();
            return new String[]{"", ""};
        }
    }

    public static boolean verifyPassword(String password, String saltBase64, String expectedHashBase64) {
        try {
            byte[] salt = Base64Helper.decode(saltBase64);
            byte[] expectedHash = Base64Helper.decode(expectedHashBase64);

            // Mismo proceso de hashing
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update(salt);
            byte[] actualHash = md.digest(password.getBytes("UTF-8"));

            return Arrays.equals(actualHash, expectedHash);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}