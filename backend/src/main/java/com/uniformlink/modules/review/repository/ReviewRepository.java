package com.uniformlink.modules.review.repository;

import com.uniformlink.modules.review.entity.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    Page<Review> findByVendorId(Long vendorId, Pageable pageable);
    Page<Review> findBySchoolId(Long schoolId, Pageable pageable);
    Page<Review> findByStatus(Review.ReviewStatus status, Pageable pageable);
    Page<Review> findByVendorIdAndStatus(Long vendorId, Review.ReviewStatus status, Pageable pageable);
    List<Review> findByVendorId(Long vendorId);
    
    @Query("SELECT AVG(r.rating) FROM Review r WHERE r.vendorId = :vendorId AND r.status = 'PUBLISHED'")
    Double getAverageRatingByVendor(Long vendorId);
}
