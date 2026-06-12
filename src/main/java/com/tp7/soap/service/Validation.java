package com.tp7.soap.service;

import java.util.regex.Pattern;

final class Validation {
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");

    private Validation() {
    }

    static void requireValidId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Validation Error: ID must be a positive integer.");
        }
    }

    static void requireValidUser(int id, String name, String email) {
        requireValidId(id);
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Validation Error: Name must not be empty.");
        }
        if (email == null || !EMAIL_PATTERN.matcher(email).matches()) {
            throw new IllegalArgumentException("Validation Error: Invalid email format.");
        }
    }
}
