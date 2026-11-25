package com.jobportal.desktop.dto;

import java.time.LocalDateTime;
import java.util.Map;

public class ValidationErrorResponseDto {
    private String apiPath;
    private String errorCode;
    private Map<String, String> validationErrors;
    private LocalDateTime errorTime;
    private String traceId;

    public ValidationErrorResponseDto() {
    }

    public ValidationErrorResponseDto(String apiPath, String errorCode, Map<String, String> validationErrors, LocalDateTime errorTime, String traceId) {
        this.apiPath = apiPath;
        this.errorCode = errorCode;
        this.validationErrors = validationErrors;
        this.errorTime = errorTime;
        this.traceId = traceId;
    }

    public String getApiPath() {
        return apiPath;
    }

    public void setApiPath(String apiPath) {
        this.apiPath = apiPath;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public Map<String, String> getValidationErrors() {
        return validationErrors;
    }

    public void setValidationErrors(Map<String, String> validationErrors) {
        this.validationErrors = validationErrors;
    }

    public LocalDateTime getErrorTime() {
        return errorTime;
    }

    public void setErrorTime(LocalDateTime errorTime) {
        this.errorTime = errorTime;
    }

    public String getTraceId() {
        return traceId;
    }

    public void setTraceId(String traceId) {
        this.traceId = traceId;
    }
}
