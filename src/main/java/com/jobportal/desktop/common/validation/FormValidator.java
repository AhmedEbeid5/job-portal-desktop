package com.jobportal.desktop.common.validation;

import com.jobportal.desktop.util.Validators;

public final class FormValidator {
    private FormValidator() {}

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

    public static String validateCompany(String name, String industry, String size, String locations,
                                         String foundingYear, String employeeCount, String website,
                                         String logoLink, String description) {
        if (Validators.isBlank(name)) return "Company name is required.";
        if (Validators.isBlank(industry)) return "Industry is required.";
        if (Validators.isBlank(size)) return "Company size is required.";
        if (Validators.isBlank(locations)) return "Locations is required.";
        if (Validators.isBlank(foundingYear)) return "Founding year is required.";
        Integer year = parseInt(foundingYear);
        if (year == null || !Validators.isValidYear(year)) return "Enter a valid founding year.";
        if (Validators.isBlank(employeeCount)) return "Employee count is required.";
        Integer employees = parseInt(employeeCount);
        if (employees == null || employees <= 0) return "Enter a valid employee count.";
        if (Validators.isBlank(website)) return "Website is required.";
        if (!Validators.isUrl(website.trim())) return "Enter a valid website URL.";
        if (!Validators.isBlank(logoLink) && !Validators.isUrl(logoLink.trim())) return "Enter a valid logo URL.";
        if (Validators.isBlank(description)) return "Description is required.";
        return null;
    }

    public static Integer parseInt(String value) {
        if (Validators.isBlank(value)) return null;
        try {
            return Integer.valueOf(value.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
