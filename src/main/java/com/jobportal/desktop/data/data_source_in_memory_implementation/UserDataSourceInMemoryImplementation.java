package com.jobportal.desktop.data.data_source_in_memory_implementation;

import com.jobportal.desktop.data.UserDataSource;
import com.jobportal.desktop.models.Company;
import com.jobportal.desktop.models.Role;
import com.jobportal.desktop.models.User;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserDataSourceInMemoryImplementation implements UserDataSource {
    private final Instant createdAt = Instant.parse("2026-01-05T08:30:00Z");
    private final List<User> users = new ArrayList<>();

    public UserDataSourceInMemoryImplementation() {
            users.add(user(1L, "System Admin", "admin@jobportal.com", "10000000001", Role.ROLE_ADMIN, null, null, "password123"));
        users.add(user(2L, "Sarah Chen", "sarah.chen@techcorp.com", "10000000002", Role.ROLE_EMPLOYER, 1L, "TechCorp Inc.", "password123"));
            users.add(user(3L, "Ahmed Ebeid", "ahmed.ebeid@example.com", "01012345678", Role.ROLE_JOB_SEEKER, null, null, "password123"));
        users.add(user(4L, "Mona Hassan", "mona.hassan@example.com", "01087654321", Role.ROLE_JOB_SEEKER, null, null, "password123"));
        users.add(user(5L, "David Kim", "david.kim@figma.com", "10000000005", Role.ROLE_EMPLOYER, 30L, "Figma", "password123"));
        users.add(user(6L, "System Admin2", "admin2@jobportal.com", "10000000006", Role.ROLE_ADMIN, null, null, "password123"));
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(users);
    }

    @Override
    public Optional<User> findById(Long id) {
        for (User user : users) {
            if (user.getId().equals(id)) {
                return Optional.of(user);
            }
        }
        return Optional.empty();
    }

    @Override
    public Optional<User> findByEmail(String email) {
        for (User user : users) {
            if (user.getEmail().equalsIgnoreCase(email)) {
                return Optional.of(user);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<User> findByRole(String role) {
        List<User> result = new ArrayList<>();
        for (User user : users) {
            if (user.getRole() != null && user.getRole().getName().equalsIgnoreCase(role)) {
                result.add(user);
            }
        }
        return result;
    }

    @Override
    public List<User> findByCompanyId(Long companyId) {
        List<User> result = new ArrayList<>();
        for (User user : users) {
            if (user.getCompany() != null && companyId.equals(user.getCompany().getId())) {
                result.add(user);
            }
        }
        return result;
    }

    @Override
    public Optional<User> updateRole(Long userId, Role role) {
        Optional<User> result = findById(userId);
        if (result.isPresent()) {
            result.get().setRole(role);
        }
        return result;
    }

    @Override
    public Optional<User> assignCompany(Long userId, Long companyId, String companyName) {
        Optional<User> result = findById(userId);
        if (result.isPresent()) {
            Company company = new Company();
            company.setId(companyId);
            company.setName(companyName);
            result.get().setCompany(company);
        }
        return result;
    }

    @Override
    public User save(User user) {
        user.setId(users.isEmpty() ? 1L : users.getLast().getId() + 1);
        user.setCreatedAt(Instant.now());
        user.setCreatedBy("SYSTEM");
        users.add(user);
        return user;
    }


    //
    private User user(long id, String name, String email, String mobileNumber, Role role, Long companyId, String companyName, String password) {
        User user = new User();
        user.setId(id);
        user.setName(name);
        user.setPasswordHash(password);
        user.setEmail(email);
        user.setMobileNumber(mobileNumber);
        user.setRole(role);
        user.setCreatedAt(createdAt);
        user.setCreatedBy("SYSTEM");

        if (companyId != null) {
            Company company = new Company();
            company.setId(companyId);
            company.setName(companyName);
            user.setCompany(company);
        }
        return user;
    }


}
