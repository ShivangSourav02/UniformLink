package com.uniformlink.modules.quotation.entity;

import com.uniformlink.common.audit.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "quotations", indexes = {
        @Index(name = "idx_vendor_id", columnList = "vendor_id"),
        @Index(name = "idx_status", columnList = "status"),
        @Index(name = "idx_created_at", columnList = "created_at")
})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Quotation extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "rfq_id", nullable = false)
    private Long rfqId;

    @Column(name = "vendor_id", nullable = false)
    private Long vendorId;

    @Column(name = "quoted_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal quotedPrice;

    @Column(name = "currency", length = 3)
    private String currency;

    @Column(name = "delivery_days")
    private Integer deliveryDays;

    @Column(name = "payment_terms", length = 255)
    private String paymentTerms;

    @Column(name = "warranty_period", length = 100)
    private String warrantyPeriod;

    @Column(name = "specifications", columnDefinition = "JSON")
    private String specifications;

    @Column(name = "notes", columnDefinition = "LONGTEXT")
    private String notes;

    @Column(name = "attachments_url", length = 500)
    private String attachmentsUrl;

    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "VARCHAR(20) DEFAULT 'DRAFT'")
    private QuotationStatus status;

    @Column(name = "valid_until")
    private LocalDate validUntil;

    public enum QuotationStatus {
        DRAFT,
        SUBMITTED,
        ACCEPTED,
        REJECTED,
        EXPIRED
    }
}
