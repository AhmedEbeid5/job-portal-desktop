package com.jobportal.desktop.common.validation;

import com.jobportal.desktop.util.Validators;

public final class AuthValidator {
    private AuthValidator() {}

    public static String validateLogin(String email, String password) {
        if (Validators.isBlank(email)) return "Email is required.";
        if (!Validators.isEmail(email.trim())) return "Enter a valid email address.";
        if (Validators.isBlank(password)) return "Password is required.";
        return null;
    }

    public static String validateSignUp(String name, String email, String phone, String password) {
        if (Validators.isBlank(name)) return "Name is required.";
        if (Validators.isBlank(email)) return "Email is required.";
        if (!Validators.isEmail(email.trim())) return "Enter a valid email address.";
        if (Validators.isBlank(phone)) return "Mobile number is required.";
        if (phone.length() != 11) return "Mobile number must be 11 digits.";
        for (int i = 0; i < phone.length(); i++) {
            char c = phone.charAt(i);
            if (c < '0' || c > '9') return "Mobile number must contain digits only.";
        }
        if (Validators.isBlank(password)) return "Password is required.";
        if (password.length() < 8) return "Password must be at least 8 characters.";
        return null;
    }

    public static String validateProfile(String jobTitle, String location, String bio) {
        if (!Validators.isBlank(jobTitle) && jobTitle.trim().length() > 80) return "Job title is too long.";
        if (!Validators.isBlank(location) && location.trim().length() > 80) return "Location is too long.";
        if (!Validators.isBlank(bio) && bio.trim().length() > 500) return "Bio must be 500 characters or less.";
        return null;
    }
}
