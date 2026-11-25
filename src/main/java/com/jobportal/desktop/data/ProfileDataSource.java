package com.jobportal.desktop.data;

import com.jobportal.desktop.dto.ProfileDto;

import java.util.List;
import java.util.Optional;

public interface ProfileDataSource {
    List<ProfileDto> findAll();

    Optional<ProfileDto> findById(Long id);

    Optional<ProfileDto> findByUserId(Long userId);

    ProfileDto save(ProfileDto profile);
}
