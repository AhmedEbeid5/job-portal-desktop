package com.jobportal.desktop.dto;

public class LoginResponseDto {
    private String message;
    private UserDto userDto;
    private String token;
    private String refreshToken;

    public LoginResponseDto() {
    }

    public LoginResponseDto(String message, UserDto userDto, String token, String refreshToken) {
        this.message = message;
        this.userDto = userDto;
        this.token = token;
        this.refreshToken = refreshToken;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public UserDto getUserDto() {
        return userDto;
    }

    public void setUserDto(UserDto userDto) {
        this.userDto = userDto;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }
}
