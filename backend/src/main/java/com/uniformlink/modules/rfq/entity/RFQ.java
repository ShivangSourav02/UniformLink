package com.uniformlink.modules.rfq.entity;

import com.uniformlink.common.audit.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "rfq", indexes = {
        @Index(name = "idx_school_id", columnList = "school_id"),
        @Index(name = "idx_status", columnList = "status"),
        @Index(name = "idx_priority", columnList = "priority"),
        @Index(name = "idx_created_at", columnList = "created_at")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RFQ extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "school_id", nullable = false)
    private Long schoolId;

    @Column(name = "title", nullable = false, length = 150)
    private String title;

    @Column(name = "description", columnDefinition = "LONGTEXT")
    private String description;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    @Column(name = "unit", length = 50)
    private String unit;

    @Column(name = "budget_range_min", precision = 10, scale = 2)
    private BigDecimal budgetRangeMin;

    @Column(name = "budget_range_max", precision = 10, scale = 2)
    private BigDecimal budgetRangeMax;

    @Column(name = "required_delivery_date")
    private LocalDate requiredDeliveryDate;

    @Column(name = "specifications", columnDefinition = "JSON")
    private String specifications;

    @Column(name = "attachments_url", length = 500)
    private String attachmentsUrl;

    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "VARCHAR(20) DEFAULT 'DRAFT'")
    private RFQStatus status;

    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "VARCHAR(20) DEFAULT 'MEDIUM'")
    private Priority priority;

    public enum RFQStatus {
        DRAFT,
        PUBLISHED,
        CLOSED,
        CANCELLED
    }

    public enum Priority {
        LOW,
        MEDIUM,
        HIGH,
        URGENT
    }
}
