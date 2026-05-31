package com.uniformlink.modules.recommendation.repository;

import com.uniformlink.modules.recommendation.entity.Recommendation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RecommendationRepository extends JpaRepository<Recommendation, Long> {
    Page<Recommendation> findBySchoolId(Long schoolId, Pageable pageable);
    List<Recommendation> findBySchoolId(Long schoolId);
    Optional<Recommendation> findBySchoolIdAndVendorId(Long schoolId, Long vendorId);
    
    @Query("SELECT r FROM Recommendation r WHERE r.schoolId = :schoolId ORDER BY r.recommendationScore DESC LIMIT 10")
    List<Recommendation> findTopRecommendationsForSchool(Long schoolId);
}
