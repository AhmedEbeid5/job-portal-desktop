package com.jobportal.desktop.data.data_source_in_memory_implementation;

import com.jobportal.desktop.data.ProfileDataSource;
import com.jobportal.desktop.dto.ProfileDto;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProfileDataSourceInMemoryImplementation implements ProfileDataSource {
    private final Instant createdAt = Instant.parse("2026-01-20T10:00:00Z");
    private final Instant updatedAt = Instant.parse("2026-02-02T10:00:00Z");
    private final List<ProfileDto> profiles = new ArrayList<>();

    public ProfileDataSourceInMemoryImplementation() {
        profiles.add(profile(1L, 3L, "Backend Java Developer", "Cairo", "Mid", "Java backend developer with four years of experience building Spring Boot services and REST APIs.", "https://ahmedebeid.dev", "ahmed-profile.png", "image/png", "ahmed-resume.pdf", "application/pdf"));
        profiles.add(profile(2L, 4L, "Product Designer", "Alexandria", "Senior", "Product designer focused on research-driven interfaces and collaborative design systems.", "https://monahassan.design", "mona-profile.png", "image/png", "mona-resume.pdf", "application/pdf"));
    }

    @Override
    public List<ProfileDto> findAll() {
        return new ArrayList<>(profiles);
    }

    @Override
    public Optional<ProfileDto> findById(Long id) {
        for (ProfileDto profile : profiles) {
            if (profile.getId().equals(id)) {
                return Optional.of(profile);
            }
        }
        return Optional.empty();
    }

    @Override
    public Optional<ProfileDto> findByUserId(Long userId) {
        for (ProfileDto profile : profiles) {
            if (profile.getUserId().equals(userId)) {
                return Optional.of(profile);
            }
        }
        return Optional.empty();
    }

    @Override
    public ProfileDto save(ProfileDto profile) {
        for (int i = profiles.size() - 1; i >= 0; i--) {
            if (profiles.get(i).getUserId().equals(profile.getUserId())) {
                profiles.remove(i);
            }
        }
        profiles.add(profile);
        return profile;
    }

    private ProfileDto profile(long id, long userId, String jobTitle, String location, String experienceLevel, String professionalBio, String portfolioWebsite, String profilePictureName, String profilePictureType, String resumeName, String resumeType) {
        return new ProfileDto(
                id,
                userId,
                jobTitle,
                location,
                experienceLevel,
                professionalBio,
                portfolioWebsite,
                null,
                profilePictureName,
                profilePictureType,
                null,
                resumeName,
                resumeType,
                createdAt,
                updatedAt
        );
    }
}
