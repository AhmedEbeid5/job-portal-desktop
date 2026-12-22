package com.jobportal.desktop.util;

import java.math.BigDecimal;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Year;
import java.util.Locale;

public final class Validators {

    private static final int MAX_EMAIL_LENGTH = 254;
    private static final int MAX_LOCAL_PART_LENGTH = 64;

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
        if (at < 1 || at > MAX_LOCAL_PART_LENGTH) return false;

        String local = s.substring(0, at);
        String domain = s.substring(at + 1);
        return isValidLocalPart(local) && isValidDomain(domain);
    }

    private static boolean isValidLocalPart(String local) {
        if (local.isEmpty()) return false;
        if (local.charAt(0) == '.' || local.charAt(local.length() - 1) == '.') return false;
        for (int i = 0; i < local.length(); i++) {
            char c = local.charAt(i);
            if (c == '.') {
                if (local.charAt(i - 1) == '.') return false;
            } else if (!isLocalChar(c)) {
                return false;
            }
        }
        return true;
    }

    private static boolean isLocalChar(char c) {
        return isLetter(c) || isDigit(c) || c == '_' || c == '%' || c == '+' || c == '-';
    }

    private static boolean isValidDomain(String domain) {
        if (domain.isEmpty()) return false;
        int labelStart = 0;
        int labelCount = 0;
        int lastLabelStart = 0;
        int lastLabelEnd = 0;
        for (int i = 0; i <= domain.length(); i++) {
            if (i == domain.length() || domain.charAt(i) == '.') {
                int len = i - labelStart;
                if (len < 1 || len > 63) return false;
                if (!isValidDomainLabel(domain, labelStart, i)) return false;
                lastLabelStart = labelStart;
                lastLabelEnd = i;
                labelCount++;
                labelStart = i + 1;
            }
        }
        return labelCount >= 2 && isValidTld(domain, lastLabelStart, lastLabelEnd);
    }

    private static boolean isValidDomainLabel(String s, int start, int end) {
        char first = s.charAt(start);
        char last = s.charAt(end - 1);
        if (!isAlphaNum(first) || !isAlphaNum(last)) return false;
        for (int i = start + 1; i < end - 1; i++) {
            char c = s.charAt(i);
            if (!isAlphaNum(c) && c != '-') return false;
        }
        return true;
    }

    private static boolean isValidTld(String s, int start, int end) {
        int len = end - start;
        if (len < 2 || len > 63) return false;
        for (int i = start; i < end; i++) {
            if (!isLetter(s.charAt(i))) return false;
        }
        return true;
    }

    private static boolean isLetter(char c) {
        return (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z');
    }

    private static boolean isDigit(char c) {
        return c >= '0' && c <= '9';
    }

    private static boolean isAlphaNum(char c) {
        return isLetter(c) || isDigit(c);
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
}