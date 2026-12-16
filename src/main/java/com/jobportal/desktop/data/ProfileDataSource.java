package com.jobportal.desktop.data;

import com.jobportal.desktop.models.Profile;
import com.jobportal.desktop.models.User;

import java.util.List;
import java.util.Optional;

public interface ProfileDataSource {
    List<Profile> findAll();

    Optional<Profile> findById(Long id);

    Optional<Profile> findByUserId(Long userId);

    Profile save(Profile profile);

    Profile saveForFirstTime(User user);
}
