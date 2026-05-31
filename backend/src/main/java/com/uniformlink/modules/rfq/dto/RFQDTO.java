package com.uniformlink.modules.rfq.dto;

import com.uniformlink.modules.rfq.entity.RFQ;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RFQDTO {
    private Long id;
    private Long schoolId;
    private String title;
    private String description;
    private Integer quantity;
    private String unit;
    private BigDecimal budgetRangeMin;
    private BigDecimal budgetRangeMax;
    private LocalDate requiredDeliveryDate;
    private String specifications;
    private String attachmentsUrl;
    private RFQ.RFQStatus status;
    private RFQ.Priority priority;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
