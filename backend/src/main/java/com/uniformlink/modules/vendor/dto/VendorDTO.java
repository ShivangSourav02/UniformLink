package com.uniformlink.modules.vendor.dto;

import com.uniformlink.modules.vendor.entity.Vendor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VendorDTO {
    private Long id;
    private Long userId;
    private String companyName;
    private String registrationNumber;
    private String taxId;
    private String address;
    private String city;
    private String state;
    private String postalCode;
    private String country;
    private String phoneNumber;
    private String website;
    private String contactPersonName;
    private String contactPersonEmail;
    private String businessType;
    private Integer yearsInBusiness;
    private String logoUrl;
    private String certificateUrl;
    private BigDecimal averageRating;
    private Integer totalReviews;
    private Vendor.VendorStatus status;
    private Vendor.VerificationStatus verificationStatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
