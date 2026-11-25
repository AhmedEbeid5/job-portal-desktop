package com.jobportal.desktop.data;

import com.jobportal.desktop.dto.UserDto;

import java.util.List;
import java.util.Optional;

public interface UserDataSource {
    List<UserDto> findAll();

    Optional<UserDto> findById(Long id);

    Optional<UserDto> findByEmail(String email);

    List<UserDto> findByRole(String role);

    List<UserDto> findByCompanyId(Long companyId);

    Optional<UserDto> updateRole(Long userId, String role);

    Optional<UserDto> assignCompany(Long userId, Long companyId, String companyName);

    UserDto save(UserDto user);
}
