package com.usermanagement.common.util;


import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public final class PasswordUtils {

    private static final PasswordEncoder encoder = new BCryptPasswordEncoder();

    /**
     * Hash a raw password using BCrypt.
     *
     * @param rawPassword the plain password
     * @return hashed password
     */

    public static String hashPassword(String rawPassword) {
        return encoder.encode(rawPassword);
    }

    /**
     * Verify if raw password matches the hashed password.
     *
     * @param rawPassword   plain password
     * @param encodedPassword hashed password
     * @return true if matches, false otherwise
     */
    public static boolean matches(String rawPassword, String encodedPassword) {
        return encoder.matches(rawPassword, encodedPassword);
    }
}