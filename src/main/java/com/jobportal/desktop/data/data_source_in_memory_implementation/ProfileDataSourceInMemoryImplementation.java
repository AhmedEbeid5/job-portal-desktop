package com.jobportal.desktop.data.data_source_in_memory_implementation;

import com.jobportal.desktop.data.ProfileDataSource;
import com.jobportal.desktop.models.Profile;
import com.jobportal.desktop.models.User;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProfileDataSourceInMemoryImplementation implements ProfileDataSource {
    private final Instant createdAt = Instant.parse("2026-01-20T10:00:00Z");
    private final Instant updatedAt = Instant.parse("2026-02-02T10:00:00Z");
    private final List<Profile> profiles = new ArrayList<>();

    public ProfileDataSourceInMemoryImplementation() {
        profiles.add(profile(1L, 3L, "Backend Java Developer", "Cairo", "Mid", "Java backend developer with four years of experience building Spring Boot services and REST APIs.", "https://ahmedebeid.dev", "ahmed-profile.png", "image/png", "ahmed-resume.pdf", "application/pdf"));
        profiles.add(profile(2L, 4L, "Product Designer", "Alexandria", "Senior", "Product designer focused on research-driven interfaces and collaborative design systems.", "https://monahassan.design", "mona-profile.png", "image/png", "mona-resume.pdf", "application/pdf"));
    }

    @Override
    public List<Profile> findAll() {
        return new ArrayList<>(profiles);
    }

    @Override
    public Optional<Profile> findById(Long id) {
        for (Profile profile : profiles) {
            if (profile.getId().equals(id)) {
                return Optional.of(profile);
            }
        }
        return Optional.empty();
    }

    @Override
    public Optional<Profile> findByUserId(Long userId) {
        for (Profile profile : profiles) {
            if (profile.getUser() != null && userId.equals(profile.getUser().getId())) {
                return Optional.of(profile);
            }
        }
        return Optional.empty();
    }

    @Override
    public Profile save(Profile profile) {
        for (int i = profiles.size() - 1; i >= 0; i--) {
            Profile existing = profiles.get(i);
            if (existing.getUser() != null
                    && profile.getUser() != null
                    && existing.getUser().getId().equals(profile.getUser().getId())) {
                profiles.remove(i);
            }
        }
        profiles.add(profile);
        return profile;
    }

    @Override
    public Profile saveForFirstTime(User user) {
        Profile profile = new Profile();
        profile.setId(profiles.isEmpty() ? 1L : profiles.getLast().getId() + 1);
        profile.setUser(user);
        profile.setCreatedAt(Instant.now());
        profile.setUpdatedAt(Instant.now());
        profile.setCreatedBy("SYSTEM");
        profiles.add(profile);
        return profile;
    }

    private Profile profile(long id, long userId, String jobTitle, String location, String experienceLevel, String professionalBio, String portfolioWebsite, String profilePictureName, String profilePictureType, String resumeName, String resumeType) {
        User user = new User();
        user.setId(userId);

        Profile profile = new Profile();
        profile.setId(id);
        profile.setUser(user);
        profile.setJobTitle(jobTitle);
        profile.setLocation(location);
        profile.setExperienceLevel(experienceLevel);
        profile.setProfessionalBio(professionalBio);
        profile.setPortfolioWebsite(portfolioWebsite);
        profile.setProfilePictureName(profilePictureName);
        profile.setProfilePictureType(profilePictureType);
        profile.setResumeName(resumeName);
        profile.setResumeType(resumeType);
        profile.setCreatedAt(createdAt);
        profile.setUpdatedAt(updatedAt);
        profile.setCreatedBy("SYSTEM");
        return profile;
    }
}
