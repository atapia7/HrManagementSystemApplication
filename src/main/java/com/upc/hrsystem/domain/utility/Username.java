package com.upc.hrsystem.domain.utility;

import lombok.experimental.UtilityClass;

import java.util.regex.Pattern;

@UtilityClass
public class Username {
    private static final Pattern USERNAME_PATTERN =
            Pattern.compile("^[a-zA-Z0-9._-]+$");

    public static String validate(String username) {
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be null or empty");
        }

        String normalizedUsername = username.toLowerCase().trim();

        if (normalizedUsername.length() < 3) {
            throw new IllegalArgumentException("Username must be at least 3 characters long");
        }

        if (normalizedUsername.length() > 300) {
            throw new IllegalArgumentException("Username cannot exceed 300 characters");
        }

        if (!USERNAME_PATTERN.matcher(normalizedUsername).matches()) {
            throw new IllegalArgumentException(
                    "Username can only contain letters, numbers, dots, underscores, and hyphens"
            );
        }

        return normalizedUsername;
    }
}