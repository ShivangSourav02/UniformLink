package com.uniformlink.modules.quotation.repository;

import com.uniformlink.modules.quotation.entity.Quotation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface QuotationRepository extends JpaRepository<Quotation, Long> {
    Page<Quotation> findByRfqId(Long rfqId, Pageable pageable);
    Page<Quotation> findByVendorId(Long vendorId, Pageable pageable);
    Page<Quotation> findByStatus(Quotation.QuotationStatus status, Pageable pageable);
    Page<Quotation> findByRfqIdAndStatus(Long rfqId, Quotation.QuotationStatus status, Pageable pageable);
    Optional<Quotation> findByRfqIdAndVendorId(Long rfqId, Long vendorId);
    List<Quotation> findByRfqId(Long rfqId);
}
