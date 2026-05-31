package com.uniformlink.modules.school.dto;

import com.uniformlink.modules.school.entity.School;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SchoolDTO {
    private Long id;
    private Long userId;
    private String schoolName;
    private String registrationNumber;
    private String address;
    private String city;
    private String state;
    private String postalCode;
    private String country;
    private String phoneNumber;
    private String website;
    private String principalName;
    private String principalEmail;
    private Integer studentCount;
    private String logoUrl;
    private School.SchoolStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
