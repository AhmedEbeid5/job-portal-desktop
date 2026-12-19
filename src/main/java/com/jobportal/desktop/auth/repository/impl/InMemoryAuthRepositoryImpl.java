package com.jobportal.desktop.auth.repository.impl;

import com.jobportal.desktop.auth.repository.AuthRepository;
import com.jobportal.desktop.data.ProfileDataSource;
import com.jobportal.desktop.data.UserDataSource;
import com.jobportal.desktop.models.Profile;
import com.jobportal.desktop.models.Role;
import com.jobportal.desktop.models.User;

import java.util.Optional;

public class InMemoryAuthRepositoryImpl implements AuthRepository {
    private final UserDataSource userDataSource;
    private final ProfileDataSource profileDataSource;

    public InMemoryAuthRepositoryImpl(UserDataSource userDataSource, ProfileDataSource profileDataSource) {
        this.userDataSource = userDataSource;
        this.profileDataSource = profileDataSource;
    }


    @Override
    public Optional<User> signUpEmployer(User user, String password) {
        try {
            User savedUser = userDataSource.save(user);
            savedUser.setPasswordHash(password); // i will hash the password before saving it
            savedUser.setRole(Role.ROLE_EMPLOYER);
            return Optional.of(savedUser);
        }catch (Exception exception){
            System.out.println("Error occurred while signing up employer: " + exception.getMessage());
            return Optional.empty();
        }
    }

    @Override
    public Optional<User> signUp(User user, String password, String jobTitle, String location, String experienceLevel, String professionalBio) {
        try {
            User savedUser = userDataSource.save(user);
            Profile p = profileDataSource.saveForFirstTime(savedUser);
            // Step 2 is optional: only store what the seeker actually entered.
            // Empty values are left untouched so the profile keeps its defaults.
            if (hasText(jobTitle)) p.setJobTitle(jobTitle.trim());
            if (hasText(location)) p.setLocation(location.trim());
            if (hasText(experienceLevel)) p.setExperienceLevel(experienceLevel.trim());
            if (hasText(professionalBio)) p.setProfessionalBio(professionalBio.trim());
            profileDataSource.save(p);
            savedUser.setProfile(p);
            savedUser.setPasswordHash(password); // i will hash the password before saving it
            savedUser.setRole(Role.ROLE_JOB_SEEKER);
            return Optional.of(savedUser);
        } catch (Exception exception) {
            System.out.println("Error occurred while signing up seeker: " + exception.getMessage());
            return Optional.empty();
        }
    }

    @Override
    public Optional<User> login(User user, String password) {
        try {
            Optional<User> found = userDataSource.findByEmail(user.getEmail());
            if (found.isEmpty()) {
                return Optional.empty();
            }
            User existing = found.get();
            if (existing.getPasswordHash() == null || !existing.getPasswordHash().equals(password)) {
                return Optional.empty();
            }
            return Optional.of(existing);
        } catch (Exception exception) {
            System.out.println("Error occurred while logging in: " + exception.getMessage());
            return Optional.empty();
        }
    }

    @Override
    public boolean emailExists(String email) {
        if (email == null || email.isBlank()) {
            return false;
        }
        return userDataSource.findByEmail(email.trim()).isPresent();
    }

    @Override
    public void logout(User user) {

    }

    private static boolean hasText(String value) {
        return value != null && !value.isBlank();
    }
}
