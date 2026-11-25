package com.jobportal.desktop.dto;

import java.time.LocalDateTime;

public class ApiResponseDto<T> {
    private boolean success;
    private String message;
    private T data;
    private String status;
    private LocalDateTime timestamp;

    public ApiResponseDto() {
    }

    public ApiResponseDto(boolean success, String message, T data, String status, LocalDateTime timestamp) {
        this.success = success;
        this.message = message;
        this.data = data;
        this.status = status;
        this.timestamp = timestamp;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
