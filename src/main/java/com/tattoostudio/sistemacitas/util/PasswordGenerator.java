package com.tattoostudio.sistemacitas.util;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * Clase temporal para generar hashes BCrypt de contraseñas
 * Ejecutar el método main para generar contraseñas encriptadas
 */
public class PasswordGenerator {

    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        
        // Generar hash para la contraseña: david1234
        String password = "david1234";
        String hashedPassword = encoder.encode(password);
        
        System.out.println("=== GENERADOR DE CONTRASEÑAS BCRYPT ===");
        System.out.println("Contraseña original: " + password);
        System.out.println("Contraseña encriptada: " + hashedPassword);
        System.out.println("\nSQL para insertar usuario:");
        System.out.println("INSERT INTO usuario (nombre, email, password, telefono, role, fecha_registro)");
        System.out.println("VALUES ('David Neita', 'davidneita@gmail.com', '" + hashedPassword + "', '3027410203', 'ROLE_ADMIN', NOW());");
        
        // Verificar que la contraseña coincide
        boolean matches = encoder.matches(password, hashedPassword);
        System.out.println("\n¿La contraseña coincide? " + matches);
    }
}
