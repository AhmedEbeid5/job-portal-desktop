package com.jobportal.desktop.data.data_source_in_memory_implementation;

import com.jobportal.desktop.data.UserDataSource;
import com.jobportal.desktop.dto.UserDto;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserDataSourceInMemoryImplementation implements UserDataSource {
    private final Instant createdAt = Instant.parse("2026-01-05T08:30:00Z");
    private final List<UserDto> users = new ArrayList<>();

    public UserDataSourceInMemoryImplementation() {
        users.add(new UserDto(1L, "System Admin", "admin@jobportal.com", "10000000001", "ROLE_ADMIN", null, null, createdAt));
        users.add(new UserDto(2L, "Sarah Chen", "sarah.chen@techcorp.com", "10000000002", "ROLE_EMPLOYER", 1L, "TechCorp Inc.", createdAt));
        users.add(new UserDto(3L, "Ahmed Ebeid", "ahmed.ebeid@example.com", "01012345678", "ROLE_JOB_SEEKER", null, null, createdAt));
        users.add(new UserDto(4L, "Mona Hassan", "mona.hassan@example.com", "01087654321", "ROLE_JOB_SEEKER", null, null, createdAt));
        users.add(new UserDto(5L, "David Kim", "david.kim@figma.com", "10000000005", "ROLE_EMPLOYER", 30L, "Figma", createdAt));
    }

    @Override
    public List<UserDto> findAll() {
        return new ArrayList<>(users);
    }

    @Override
    public Optional<UserDto> findById(Long id) {
        return users.stream()
                .filter(user -> user.getUserId().equals(id))
                .findFirst();
    }

    @Override
    public Optional<UserDto> findByEmail(String email) {
        return users.stream()
                .filter(user -> user.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }

    @Override
    public List<UserDto> findByRole(String role) {
        return users.stream()
                .filter(user -> user.getRole().equalsIgnoreCase(role))
                .collect(java.util.stream.Collectors.toList());
    }

    @Override
    public List<UserDto> findByCompanyId(Long companyId) {
        return users.stream()
                .filter(user -> companyId.equals(user.getCompanyId()))
                .collect(java.util.stream.Collectors.toList());
    }

    @Override
    public Optional<UserDto> updateRole(Long userId, String role) {
        Optional<UserDto> result = findById(userId);
        result.ifPresent(user -> user.setRole(role));
        return result;
    }

    @Override
    public Optional<UserDto> assignCompany(Long userId, Long companyId, String companyName) {
        Optional<UserDto> result = findById(userId);
        result.ifPresent(user -> {
            user.setCompanyId(companyId);
            user.setCompanyName(companyName);
        });
        return result;
    }

    @Override
    public UserDto save(UserDto user) {
        users.add(user);
        return user;
    }
}
