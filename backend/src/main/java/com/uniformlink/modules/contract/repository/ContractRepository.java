package com.uniformlink.modules.contract.repository;

import com.uniformlink.modules.contract.entity.Contract;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ContractRepository extends JpaRepository<Contract, Long> {
    Optional<Contract> findByContractNumber(String contractNumber);
    Page<Contract> findBySchoolId(Long schoolId, Pageable pageable);
    Page<Contract> findByVendorId(Long vendorId, Pageable pageable);
    Page<Contract> findByStatus(Contract.ContractStatus status, Pageable pageable);
    Page<Contract> findBySchoolIdAndStatus(Long schoolId, Contract.ContractStatus status, Pageable pageable);
    Page<Contract> findByVendorIdAndStatus(Long vendorId, Contract.ContractStatus status, Pageable pageable);
    boolean existsByQuotationId(Long quotationId);
}
