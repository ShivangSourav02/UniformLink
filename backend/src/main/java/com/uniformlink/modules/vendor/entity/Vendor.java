package com.uniformlink.modules.vendor.entity;

import com.uniformlink.common.audit.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "vendors", indexes = {
        @Index(name = "idx_city", columnList = "city"),
        @Index(name = "idx_status", columnList = "status"),
        @Index(name = "idx_verification_status", columnList = "verification_status"),
        @Index(name = "idx_average_rating", columnList = "average_rating")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vendor extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", unique = true, nullable = false)
    private Long userId;

    @Column(name = "company_name", nullable = false, length = 150)
    private String companyName;

    @Column(name = "registration_number", unique = true, nullable = false, length = 50)
    private String registrationNumber;

    @Column(name = "tax_id", unique = true, length = 50)
    private String taxId;

    @Column(name = "address", nullable = false, length = 255)
    private String address;

    @Column(name = "city", nullable = false, length = 50)
    private String city;

    @Column(name = "state", nullable = false, length = 50)
    private String state;

    @Column(name = "postal_code", length = 10)
    private String postalCode;

    @Column(name = "country", nullable = false, length = 50)
    private String country;

    @Column(name = "phone_number", length = 20)
    private String phoneNumber;

    @Column(name = "website", length = 255)
    private String website;

    @Column(name = "contact_person_name", length = 100)
    private String contactPersonName;

    @Column(name = "contact_person_email", length = 100)
    private String contactPersonEmail;

    @Column(name = "business_type", length = 50)
    private String businessType;

    @Column(name = "years_in_business")
    private Integer yearsInBusiness;

    @Column(name = "logo_url", length = 500)
    private String logoUrl;

    @Column(name = "certificate_url", length = 500)
    private String certificateUrl;

    @Column(name = "average_rating", precision = 3, scale = 2)
    private BigDecimal averageRating;

    @Column(name = "total_reviews")
    private Integer totalReviews;

    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "VARCHAR(20) DEFAULT 'PENDING'")
    private VendorStatus status;

    @Enumerated(EnumType.STRING)
    @Column(name = "verification_status", columnDefinition = "VARCHAR(20) DEFAULT 'UNVERIFIED'")
    private VerificationStatus verificationStatus;

    public enum VendorStatus {
        ACTIVE,
        INACTIVE,
        SUSPENDED,
        PENDING
    }

    public enum VerificationStatus {
        VERIFIED,
        UNVERIFIED,
        REJECTED
    }
}
