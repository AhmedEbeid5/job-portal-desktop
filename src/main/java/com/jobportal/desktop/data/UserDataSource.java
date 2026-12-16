package com.jobportal.desktop.data;

import com.jobportal.desktop.models.Role;
import com.jobportal.desktop.models.User;

import java.util.List;
import java.util.Optional;

public interface UserDataSource {
    List<User> findAll();

    Optional<User> findById(Long id);

    Optional<User> findByEmail(String email);

    List<User> findByRole(String role);

    List<User> findByCompanyId(Long companyId);

    Optional<User> updateRole(Long userId, Role role);

    Optional<User> assignCompany(Long userId, Long companyId, String companyName);

    User save(User user);
}
