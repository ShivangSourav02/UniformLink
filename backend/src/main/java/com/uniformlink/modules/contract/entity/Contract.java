package com.uniformlink.modules.contract.entity;

import com.uniformlink.common.audit.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "contracts", indexes = {
        @Index(name = "idx_school_id", columnList = "school_id"),
        @Index(name = "idx_vendor_id", columnList = "vendor_id"),
        @Index(name = "idx_status", columnList = "status")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Contract extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "rfq_id", nullable = false)
    private Long rfqId;

    @Column(name = "quotation_id", nullable = false)
    private Long quotationId;

    @Column(name = "school_id", nullable = false)
    private Long schoolId;

    @Column(name = "vendor_id", nullable = false)
    private Long vendorId;

    @Column(name = "contract_number", unique = true, nullable = false, length = 50)
    private String contractNumber;

    @Column(name = "total_amount", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalAmount;

    @Column(name = "currency", length = 3)
    private String currency;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;

    @Column(name = "delivery_schedule", columnDefinition = "JSON")
    private String deliverySchedule;

    @Column(name = "payment_schedule", columnDefinition = "JSON")
    private String paymentSchedule;

    @Column(name = "terms_and_conditions", columnDefinition = "LONGTEXT")
    private String termsAndConditions;

    @Column(name = "contract_document_url", length = 500)
    private String contractDocumentUrl;

    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "VARCHAR(20) DEFAULT 'DRAFT'")
    private ContractStatus status;

    @Column(name = "signed_by_school_date")
    private LocalDateTime signedBySchoolDate;

    @Column(name = "signed_by_vendor_date")
    private LocalDateTime signedByVendorDate;

    public enum ContractStatus {
        DRAFT,
        SIGNED,
        ACTIVE,
        COMPLETED,
        CANCELLED
    }
}
