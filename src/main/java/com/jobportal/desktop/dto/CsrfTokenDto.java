package com.jobportal.desktop.dto;

public class CsrfTokenDto {
    private String tokenValue;
    private String headerName;
    private String parameterName;

    public CsrfTokenDto() {
    }

    public CsrfTokenDto(String tokenValue, String headerName, String parameterName) {
        this.tokenValue = tokenValue;
        this.headerName = headerName;
        this.parameterName = parameterName;
    }

    public String getTokenValue() {
        return tokenValue;
    }

    public void setTokenValue(String tokenValue) {
        this.tokenValue = tokenValue;
    }

    public String getHeaderName() {
        return headerName;
    }

    public void setHeaderName(String headerName) {
        this.headerName = headerName;
    }

    public String getParameterName() {
        return parameterName;
    }

    public void setParameterName(String parameterName) {
        this.parameterName = parameterName;
    }
}
