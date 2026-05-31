package com.uniformlink.modules.recommendation.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RecommendationDTO {
    private Long id;
    private Long schoolId;
    private Long vendorId;
    private BigDecimal recommendationScore;
    private String recommendationReason;
    private String algorithmVersion;
}
