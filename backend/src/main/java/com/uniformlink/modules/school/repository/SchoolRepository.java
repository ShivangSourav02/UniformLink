package com.uniformlink.modules.school.repository;

import com.uniformlink.modules.school.entity.School;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SchoolRepository extends JpaRepository<School, Long> {
    Optional<School> findByUserId(Long userId);
    Optional<School> findByRegistrationNumber(String registrationNumber);
    Page<School> findByCity(String city, Pageable pageable);
    Page<School> findByStatus(School.SchoolStatus status, Pageable pageable);
    boolean existsByRegistrationNumber(String registrationNumber);
}
