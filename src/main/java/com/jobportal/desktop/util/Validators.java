package com.jobportal.desktop.util;

import java.math.BigDecimal;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Year;
import java.util.Locale;
import java.util.regex.Pattern;

public final class Validators {

    private static final int MAX_EMAIL_LENGTH = 254;      // RFC 5321 total length
    private static final int MAX_LOCAL_PART_LENGTH = 64;  // RFC 5321 local part (before '@')

    // Local part: dot-separated chunks, so no leading, trailing or consecutive dots.
    // Domain: one or more labels, each alphanumeric with optional interior hyphens
    // (1-63 chars), followed by an alphabetic TLD. Empty labels ("a@.com", "a@foo..com")
    // cannot match because every label must start with an alphanumeric character.
    private static final Pattern EMAIL = Pattern.compile(
            "^[A-Za-z0-9_%+-]+(?:\\.[A-Za-z0-9_%+-]+)*"
                    + "@(?:[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?\\.)+"
                    + "[A-Za-z]{2,63}$");

    private Validators() {}

    public static boolean isBlank(String s) {
        return s == null || s.isBlank();
    }

    /**
     * Validates an email address.
     * Intentionally stricter than the full RFC: quoted local parts and
     * IP-literal domains are rejected.
     */
    public static boolean isEmail(String s) {
        if (s == null || s.length() > MAX_EMAIL_LENGTH) return false;

        int at = s.lastIndexOf('@');
        // 'at' is the length of the local part: reject missing '@', empty or too-long local part
        if (at < 1 || at > MAX_LOCAL_PART_LENGTH) return false;

        return EMAIL.matcher(s).matches();
    }

    /**
     * Accepts only absolute http/https URLs that have a host.
     * The scheme is case-insensitive ("HTTPS://example.com" is valid).
     * Rejects "http://", "https:///path" and "ftp://example.com".
     */
    public static boolean isUrl(String s) {
        if (isBlank(s)) return false;
        try {
            URI uri = new URI(s.trim());
            String scheme = uri.getScheme();
            if (scheme == null) return false;
            String lower = scheme.toLowerCase(Locale.ROOT);
            if (!lower.equals("http") && !lower.equals("https")) return false;
            String host = uri.getHost();
            return host != null && !host.isBlank() && (uri.getPort() == -1 || uri.getPort() <= 65535);
        } catch (URISyntaxException e) {
            return false;
        }
    }

    public static boolean isValidYear(int year) {
        return year > 1800 && year <= Year.now().getValue();
    }

    /**
     * Validates a salary range using BigDecimal bounds.
     *
     * Null handling: a null bound means "not specified", so the range is open
     * on that side. Both null is valid here; whether a salary is required is a
     * separate check done by the form.
     *
     * Rules for non-null bounds:
     *  - a bound must not be negative (zero is allowed)
     *  - when both are present, min must be <= max
     *
     * compareTo is used, not equals, so 1000 and 1000.00 are treated as equal.
     */
    public static boolean isSalaryRange(BigDecimal min, BigDecimal max) {
        if (min != null && min.signum() < 0) return false;
        if (max != null && max.signum() < 0) return false;
        if (min != null && max != null) return min.compareTo(max) <= 0;
        return true;
    }

    /** Convenience overload for whole-number callers. */
    public static boolean isSalaryRange(long min, long max) {
        return isSalaryRange(BigDecimal.valueOf(min), BigDecimal.valueOf(max));
    }
}