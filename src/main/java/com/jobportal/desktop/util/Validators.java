package com.jobportal.desktop.util;

import java.net.URI;
import java.time.Year;
import java.util.regex.Pattern;

public final class Validators {
    private static final Pattern EMAIL = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    public static boolean isBlank(String s) { return s == null || s.isBlank(); }
    public static boolean isEmail(String s) { return s != null && EMAIL.matcher(s).matches(); }

    public static boolean isUrl(String s) {
        try { new URI(s).toURL(); return s.startsWith("http"); }
        catch (Exception e) { return false; }
    }

    public static boolean isValidYear(int year) {
        return year > 1800 && year <= Year.now().getValue();   // founding year can't be in the future
    }

    public static boolean isSalaryRange(int min, int max) { return min <= max; }
}