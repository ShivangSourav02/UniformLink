package com.uniformlink.modules.vendor.repository;

import com.uniformlink.modules.vendor.entity.Vendor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Optional;

@Repository
public interface VendorRepository extends JpaRepository<Vendor, Long> {
    Optional<Vendor> findByUserId(Long userId);
    Optional<Vendor> findByRegistrationNumber(String registrationNumber);
    Page<Vendor> findByStatus(Vendor.VendorStatus status, Pageable pageable);
    Page<Vendor> findByVerificationStatus(Vendor.VerificationStatus status, Pageable pageable);
    Page<Vendor> findByCity(String city, Pageable pageable);
    Page<Vendor> findByBusinessType(String businessType, Pageable pageable);
    
    @Query("SELECT v FROM Vendor v WHERE v.averageRating >= :minRating AND v.status = 'ACTIVE' ORDER BY v.averageRating DESC")
    Page<Vendor> findTopVendorsByRating(BigDecimal minRating, Pageable pageable);
    
    boolean existsByRegistrationNumber(String registrationNumber);
}
