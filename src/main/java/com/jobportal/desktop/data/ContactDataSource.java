package com.jobportal.desktop.data;

import com.jobportal.desktop.dto.ContactResponseDto;
import com.jobportal.desktop.dto.PageResponseDto;

import java.util.List;
import java.util.Optional;

public interface ContactDataSource {
    List<ContactResponseDto> findAll();

    List<ContactResponseDto> findByStatus(String status);

    List<ContactResponseDto> findPending();

    List<ContactResponseDto> findNew();

    Optional<ContactResponseDto> findById(Long id);

    PageResponseDto<ContactResponseDto> findPage(int pageNumber, int pageSize, String sortBy, String sortDir);

    ContactResponseDto save(ContactResponseDto contact);

    Optional<ContactResponseDto> updateStatus(Long id, String status);
}
