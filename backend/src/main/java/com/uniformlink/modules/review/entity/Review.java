package com.uniformlink.modules.review.entity;

import com.uniformlink.common.audit.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "reviews", indexes = {
        @Index(name = "idx_vendor_id", columnList = "vendor_id"),
        @Index(name = "idx_school_id", columnList = "school_id"),
        @Index(name = "idx_rating", columnList = "rating"),
        @Index(name = "idx_status", columnList = "status")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Review extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "vendor_id", nullable = false)
    private Long vendorId;

    @Column(name = "school_id", nullable = false)
    private Long schoolId;

    @Column(name = "contract_id")
    private Long contractId;

    @Column(name = "rating", nullable = false)
    private Integer rating;

    @Column(name = "comment", columnDefinition = "LONGTEXT")
    private String comment;

    @Column(name = "quality_rating")
    private Integer qualityRating;

    @Column(name = "delivery_rating")
    private Integer deliveryRating;

    @Column(name = "communication_rating")
    private Integer communicationRating;

    @Column(name = "price_rating")
    private Integer priceRating;

    @Column(name = "would_recommend")
    private Boolean wouldRecommend;

    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "VARCHAR(30) DEFAULT 'PENDING_REVIEW'")
    private ReviewStatus status;

    public enum ReviewStatus {
        PUBLISHED,
        PENDING_REVIEW,
        REJECTED
    }
}
