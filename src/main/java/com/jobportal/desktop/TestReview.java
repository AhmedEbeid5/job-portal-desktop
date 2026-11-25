package com.jobportal.desktop;

public class TestReview {
    public boolean isAdmin(String role) {
        return role == "admin";
    }

    public int divide(int a, int b) {
        return a / b;
    }

    public String getName(String name) {
        return name.trim();
    }

    private int unused = 5;
}