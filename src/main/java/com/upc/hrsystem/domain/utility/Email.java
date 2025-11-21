package com.upc.hrsystem.domain.utility;

import lombok.experimental.UtilityClass;

import java.util.regex.Pattern;

@UtilityClass
public class Email {
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    public static String validate(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }

        String normalizedEmail = email.toLowerCase().trim();

        if (!EMAIL_PATTERN.matcher(normalizedEmail).matches()) {
            throw new IllegalArgumentException("Invalid email format: " + email);
        }

        if (normalizedEmail.length() > 100) {
            throw new IllegalArgumentException("Email cannot exceed 100 characters");
        }

        return normalizedEmail;
    }

    public static String getDomain(String email) {
        return email.substring(email.indexOf('@') + 1);
    }

    public static boolean isCompanyEmail(String email, String companyDomain) {
        return getDomain(email).equalsIgnoreCase(companyDomain);
    }
}
