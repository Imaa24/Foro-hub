package com.alura.forohub.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordEncoderUtil {

    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String password = "123456";
        String encodedPassword = encoder.encode(password);

        System.out.println("COPIA ESTE HASH: " + encodedPassword);

        boolean matches = encoder.matches(password, encodedPassword);
        System.out.println("Verificación: " + (matches ? "Coincide" : "No coincide"));
    }
}
