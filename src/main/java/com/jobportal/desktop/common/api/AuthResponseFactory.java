package com.jobportal.desktop.common.api;

import com.jobportal.desktop.data.UserDataSource;
import com.jobportal.desktop.dto.ApiResponseDto;
import com.jobportal.desktop.dto.ErrorResponseDto;
import com.jobportal.desktop.dto.LoginResponseDto;
import com.jobportal.desktop.dto.UserDto;
import com.jobportal.desktop.dto.ValidationErrorResponseDto;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

public final class AuthResponseFactory {
    private static final LocalDateTime TIMESTAMP = LocalDateTime.parse("2026-02-20T10:00:00");

    private AuthResponseFactory() {
    }

    public static LoginResponseDto login(UserDataSource userDataSource) {
        Optional<UserDto> userResult = userDataSource.findById(3L);
        if (userResult.isEmpty()) {
            throw new NoSuchElementException("User not found: 3");
        }
        UserDto user = userResult.get();
        return new LoginResponseDto("OK", user, "mock-access-token", "mock-refresh-token");
    }

    // public static RefreshResponseDto refresh() {
    //     return new RefreshResponseDto("OK", "mock-access-token-refreshed", "mock-refresh-token-rotated");
    // }

    public static ApiResponseDto<Void> registrationResponse() {
        return success("User registered successfully", "CREATED");
    }

    public static ApiResponseDto<Void> logoutResponse() {
        return success("Logged out successfully", "OK");
    }

    public static ApiResponseDto<Void> contactSubmissionResponse() {
        return success("Contact message saved successfully.", "CREATED");
    }

    public static ApiResponseDto<Void> contactStatusUpdatedResponse() {
        return success("Contact status updated successfully", "OK");
    }

    public static ApiResponseDto<Void> companyCreatedResponse() {
        return success("Company created successfully", "CREATED");
    }

    public static ErrorResponseDto errorResponse() {
        return new ErrorResponseDto("/jobportal/api/jobs/999", "NOT_FOUND", "Job not found", TIMESTAMP, "mock-trace-id");
    }

    public static ValidationErrorResponseDto validationErrorResponse() {
        return new ValidationErrorResponseDto(
                "/jobportal/api/auth/register/public",
                "BAD_REQUEST",
                Map.of("email", "must be well-formed", "mobileNumber", "must be 11 digits"),
                TIMESTAMP,
                "mock-trace-id"
        );
    }

    private static ApiResponseDto<Void> success(String message, String status) {
        return new ApiResponseDto<>(true, message, null, status, TIMESTAMP);
    }
}
