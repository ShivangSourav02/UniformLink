package com.uniformlink.modules.recommendation.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "recommendations", indexes = {
        @Index(name = "idx_school_id", columnList = "school_id"),
        @Index(name = "idx_recommendation_score", columnList = "recommendation_score")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Recommendation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "school_id", nullable = false)
    private Long schoolId;

    @Column(name = "vendor_id", nullable = false)
    private Long vendorId;

    @Column(name = "recommendation_score", nullable = false, precision = 5, scale = 2)
    private BigDecimal recommendationScore;

    @Column(name = "recommendation_reason", length = 255)
    private String recommendationReason;

    @Column(name = "algorithm_version", length = 50)
    private String algorithmVersion;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
