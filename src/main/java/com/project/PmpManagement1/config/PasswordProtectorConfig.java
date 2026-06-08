package com.project.PmpManagement1.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class PasswordProtectorConfig {
//    // Create an encoder instance with a workload factor (e.g., 10 is default, 14 is stronger)
//    private static final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(14); //
//
//    /**
//     * Hashes the plain-text password securely.
//     * This hash is what you store in your database.
//     * @param plainPassword The user's original password.
//     * @return The secure, hashed password string.
//     */
//    public static String hashPassword(String plainPassword) {
//        return encoder.encode(plainPassword);
//    }
//
//    /**
//     * Verifies a plain-text password against a stored hash.
//     * @param plainPassword The password entered by the user during login.
//     * @param storedHash The hashed password retrieved from the database.
//     * @return true if the passwords match, false otherwise.
//     */
//    public static boolean verifyPassword(String plainPassword, String storedHash) {
//        return encoder.matches(plainPassword, storedHash);
//    }
@Bean
public PasswordEncoder passwordEncoder() {
    // This creates a reusable bean in the Spring Context
    return new BCryptPasswordEncoder();
}
}
