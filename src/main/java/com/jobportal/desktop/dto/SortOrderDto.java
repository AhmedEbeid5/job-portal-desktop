package com.jobportal.desktop.dto;

public class SortOrderDto {
    private String direction;
    private String property;
    private boolean ignoreCase;
    private String nullHandling;

    public SortOrderDto() {
    }

    public SortOrderDto(String direction, String property, boolean ignoreCase, String nullHandling) {
        this.direction = direction;
        this.property = property;
        this.ignoreCase = ignoreCase;
        this.nullHandling = nullHandling;
    }

    public String getDirection() {
        return direction;
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }

    public String getProperty() {
        return property;
    }

    public void setProperty(String property) {
        this.property = property;
    }

    public boolean isIgnoreCase() {
        return ignoreCase;
    }

    public void setIgnoreCase(boolean ignoreCase) {
        this.ignoreCase = ignoreCase;
    }

    public String getNullHandling() {
        return nullHandling;
    }

    public void setNullHandling(String nullHandling) {
        this.nullHandling = nullHandling;
    }
}
