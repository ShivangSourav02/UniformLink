package com.uniformlink.modules.school.service;

import com.uniformlink.common.exception.ResourceNotFoundException;
import com.uniformlink.modules.school.dto.SchoolDTO;
import com.uniformlink.modules.school.entity.School;
import com.uniformlink.modules.school.repository.SchoolRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class SchoolService {

    private final SchoolRepository schoolRepository;

    @Transactional
    public SchoolDTO createSchool(SchoolDTO schoolDTO) {
        School school = mapToEntity(schoolDTO);
        School savedSchool = schoolRepository.save(school);
        log.info("School created successfully with ID: {}", savedSchool.getId());
        return mapToDTO(savedSchool);
    }

    public SchoolDTO getSchoolById(Long id) {
        School school = schoolRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("School", "id", id));
        return mapToDTO(school);
    }

    public SchoolDTO getSchoolByUserId(Long userId) {
        School school = schoolRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("School", "userId", userId));
        return mapToDTO(school);
    }

    public Page<SchoolDTO> getAllSchools(Pageable pageable) {
        return schoolRepository.findAll(pageable)
                .map(this::mapToDTO);
    }

    public Page<SchoolDTO> getSchoolsByStatus(School.SchoolStatus status, Pageable pageable) {
        return schoolRepository.findByStatus(status, pageable)
                .map(this::mapToDTO);
    }

    @Transactional
    public SchoolDTO updateSchool(Long id, SchoolDTO schoolDTO) {
        School school = schoolRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("School", "id", id));

        updateSchoolFields(school, schoolDTO);
        School updatedSchool = schoolRepository.save(school);
        log.info("School updated successfully with ID: {}", updatedSchool.getId());
        return mapToDTO(updatedSchool);
    }

    @Transactional
    public void deleteSchool(Long id) {
        School school = schoolRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("School", "id", id));
        schoolRepository.delete(school);
        log.info("School deleted successfully with ID: {}", id);
    }

    private void updateSchoolFields(School school, SchoolDTO dto) {
        if (dto.getSchoolName() != null) school.setSchoolName(dto.getSchoolName());
        if (dto.getAddress() != null) school.setAddress(dto.getAddress());
        if (dto.getCity() != null) school.setCity(dto.getCity());
        if (dto.getState() != null) school.setState(dto.getState());
        if (dto.getCountry() != null) school.setCountry(dto.getCountry());
        if (dto.getPhoneNumber() != null) school.setPhoneNumber(dto.getPhoneNumber());
        if (dto.getWebsite() != null) school.setWebsite(dto.getWebsite());
        if (dto.getPrincipalName() != null) school.setPrincipalName(dto.getPrincipalName());
        if (dto.getPrincipalEmail() != null) school.setPrincipalEmail(dto.getPrincipalEmail());
        if (dto.getStudentCount() != null) school.setStudentCount(dto.getStudentCount());
        if (dto.getLogoUrl() != null) school.setLogoUrl(dto.getLogoUrl());
        if (dto.getStatus() != null) school.setStatus(dto.getStatus());
    }

    private SchoolDTO mapToDTO(School school) {
        return SchoolDTO.builder()
                .id(school.getId())
                .userId(school.getUserId())
                .schoolName(school.getSchoolName())
                .registrationNumber(school.getRegistrationNumber())
                .address(school.getAddress())
                .city(school.getCity())
                .state(school.getState())
                .postalCode(school.getPostalCode())
                .country(school.getCountry())
                .phoneNumber(school.getPhoneNumber())
                .website(school.getWebsite())
                .principalName(school.getPrincipalName())
                .principalEmail(school.getPrincipalEmail())
                .studentCount(school.getStudentCount())
                .logoUrl(school.getLogoUrl())
                .status(school.getStatus())
                .createdAt(school.getCreatedAt())
                .updatedAt(school.getUpdatedAt())
                .build();
    }

    private School mapToEntity(SchoolDTO dto) {
        return School.builder()
                .userId(dto.getUserId())
                .schoolName(dto.getSchoolName())
                .registrationNumber(dto.getRegistrationNumber())
                .address(dto.getAddress())
                .city(dto.getCity())
                .state(dto.getState())
                .postalCode(dto.getPostalCode())
                .country(dto.getCountry())
                .phoneNumber(dto.getPhoneNumber())
                .website(dto.getWebsite())
                .principalName(dto.getPrincipalName())
                .principalEmail(dto.getPrincipalEmail())
                .studentCount(dto.getStudentCount())
                .logoUrl(dto.getLogoUrl())
                .status(dto.getStatus())
                .build();
    }
}
