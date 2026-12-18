package com.jobportal.desktop.user.repository.impl;

import com.jobportal.desktop.data.ProfileDataSource;
import com.jobportal.desktop.data.UserDataSource;
import com.jobportal.desktop.models.Profile;
import com.jobportal.desktop.models.User;
import com.jobportal.desktop.user.repository.ProfileRepository;

import java.time.Instant;
import java.util.NoSuchElementException;

public class InMemoryProfileRepository implements ProfileRepository {

    private final UserDataSource userDataSource;
    private final ProfileDataSource profileDataSource;

    public InMemoryProfileRepository(UserDataSource userDataSource, ProfileDataSource profileDataSource) {
        this.userDataSource = userDataSource;
        this.profileDataSource = profileDataSource;
    }

    @Override
    public User findUser(Long userId) {
        User user = userDataSource.findById(userId)
                .orElseThrow(() -> new NoSuchElementException("User not found: " + userId));
        Profile profile = findByUserId(userId);
        user.setProfile(profile);
        profile.setUser(user);
        return user;
    }

    @Override
    public Profile findByUserId(Long userId) {
        return profileDataSource.findByUserId(userId).orElseGet(() -> {
            Profile profile = new Profile();
            User user = userDataSource.findById(userId).orElse(null);
            profile.setUser(user);
            profile.setCreatedAt(Instant.now());
            profile.setCreatedBy("SYSTEM");
            return profileDataSource.save(profile);
        });
    }

    @Override
    public void updateDetails(Long userId, String jobTitle, String location, String experienceLevel,
                              String professionalBio, String portfolioWebsite) {
        Profile profile = findByUserId(userId);
        profile.setJobTitle(jobTitle);
        profile.setLocation(location);
        profile.setExperienceLevel(experienceLevel);
        profile.setProfessionalBio(professionalBio);
        profile.setPortfolioWebsite(portfolioWebsite);
        profile.setUpdatedAt(Instant.now());
        profileDataSource.save(profile);
    }

    @Override
    public void updatePhoto(Long userId, byte[] bytes, String name, String type) {
        Profile profile = findByUserId(userId);
        profile.setProfilePicture(bytes);
        profile.setProfilePictureName(name);
        profile.setProfilePictureType(type);
        profile.setUpdatedAt(Instant.now());
        profileDataSource.save(profile);
    }

    @Override
    public void updateResume(Long userId, byte[] bytes, String name, String type) {
        Profile profile = findByUserId(userId);
        profile.setResume(bytes);
        profile.setResumeName(name);
        profile.setResumeType(type);
        profile.setUpdatedAt(Instant.now());
        profileDataSource.save(profile);
    }
}
