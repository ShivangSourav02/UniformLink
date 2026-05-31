package com.uniformlink.modules.rfq.repository;

import com.uniformlink.modules.rfq.entity.RFQ;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RFQRepository extends JpaRepository<RFQ, Long> {
    Page<RFQ> findBySchoolId(Long schoolId, Pageable pageable);
    Page<RFQ> findByStatus(RFQ.RFQStatus status, Pageable pageable);
    Page<RFQ> findByPriority(RFQ.Priority priority, Pageable pageable);
    Page<RFQ> findBySchoolIdAndStatus(Long schoolId, RFQ.RFQStatus status, Pageable pageable);
    List<RFQ> findByStatus(RFQ.RFQStatus status);
}
