package com.jobportal.desktop.auth.repository;

import com.jobportal.desktop.models.User;

import java.util.Optional;

public interface AuthRepository {
    Optional<User> signUpEmployer(User user, String password);
    Optional<User> signUp(User user, String password, String jobTitle, String location, String experienceLevel, String professionalBio);
    Optional<User> login(User user, String password);
    void logout(User user);

}
