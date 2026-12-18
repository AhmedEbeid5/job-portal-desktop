package com.jobportal.desktop.user.repository;

import com.jobportal.desktop.models.Profile;
import com.jobportal.desktop.models.User;

public interface ProfileRepository {
    User findUser(Long userId);
    Profile findByUserId(Long userId);
    void updateDetails(Long userId, String jobTitle, String location, String experienceLevel, String professionalBio, String portfolioWebsite);
    void updatePhoto(Long userId, byte[] bytes, String name, String type);
    void updateResume(Long userId, byte[] bytes, String name, String type);
}
