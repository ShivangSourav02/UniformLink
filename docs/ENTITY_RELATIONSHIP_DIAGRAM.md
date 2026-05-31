```mermaid
erDiagram
    USERS ||--o| SCHOOLS : creates
    USERS ||--o| VENDORS : creates
    USERS ||--|| USERS : admin_of
    
    SCHOOLS ||--o{ RFQ : creates
    SCHOOLS ||--o{ CONTRACTS : signs
    SCHOOLS ||--o{ REVIEWS : writes
    
    VENDORS ||--o{ QUOTATIONS : submits
    VENDORS ||--o{ CONTRACTS : signs
    VENDORS ||--o{ REVIEWS : receives
    VENDORS ||--|| VENDOR_PERFORMANCE_METRICS : has
    
    RFQ ||--o{ QUOTATIONS : "receives"
    RFQ ||--|| CONTRACTS : "creates"
    
    QUOTATIONS ||--|| CONTRACTS : "accepted_becomes"
    
    CONTRACTS ||--o{ REVIEWS : "evaluated_by"
    
    SCHOOLS ||--o{ RECOMMENDATIONS : "receives"
    VENDORS ||--o{ RECOMMENDATIONS : "recommended"
    
    USERS ||--o{ NOTIFICATIONS : receives
    
    SCHOOLS ||--o{ AUDIT_LOGS : generates
    VENDORS ||--o{ AUDIT_LOGS : generates
    RFQ ||--o{ AUDIT_LOGS : generates
    QUOTATIONS ||--o{ AUDIT_LOGS : generates
    CONTRACTS ||--o{ AUDIT_LOGS : generates

    USERS {
        long id PK
        string username UK
        string email UK
        string password
        string first_name
        string last_name
        string phone_number
        enum role "ADMIN,SCHOOL,VENDOR"
        enum status "ACTIVE,INACTIVE,SUSPENDED"
        timestamp created_at
        timestamp updated_at
    }

    SCHOOLS {
        long id PK
        long user_id FK "UK"
        string school_name
        string registration_number UK
        string address
        string city
        string state
        string country
        string phone_number
        string website
        string principal_name
        string principal_email
        int student_count
        string logo_url
        enum status "ACTIVE,INACTIVE,PENDING"
        timestamp created_at
        timestamp updated_at
    }

    VENDORS {
        long id PK
        long user_id FK "UK"
        string company_name
        string registration_number UK
        string tax_id UK
        string address
        string city
        string state
        string country
        string phone_number
        string website
        string contact_person_name
        string contact_person_email
        string business_type
        int years_in_business
        string logo_url
        string certificate_url
        decimal average_rating
        int total_reviews
        enum status "ACTIVE,INACTIVE,SUSPENDED,PENDING"
        enum verification_status "VERIFIED,UNVERIFIED,REJECTED"
        timestamp created_at
        timestamp updated_at
    }

    RFQ {
        long id PK
        long school_id FK
        string title
        text description
        int quantity
        string unit
        decimal budget_range_min
        decimal budget_range_max
        date required_delivery_date
        json specifications
        string attachments_url
        enum status "DRAFT,PUBLISHED,CLOSED,CANCELLED"
        enum priority "LOW,MEDIUM,HIGH,URGENT"
        timestamp created_at
        timestamp updated_at
    }

    QUOTATIONS {
        long id PK
        long rfq_id FK
        long vendor_id FK
        decimal quoted_price
        string currency
        int delivery_days
        string payment_terms
        string warranty_period
        json specifications
        text notes
        string attachments_url
        enum status "DRAFT,SUBMITTED,ACCEPTED,REJECTED,EXPIRED"
        date valid_until
        timestamp created_at
        timestamp updated_at
    }

    CONTRACTS {
        long id PK
        long rfq_id FK
        long quotation_id FK
        long school_id FK
        long vendor_id FK
        string contract_number UK
        decimal total_amount
        string currency
        date start_date
        date end_date
        json delivery_schedule
        json payment_schedule
        text terms_and_conditions
        string contract_document_url
        enum status "DRAFT,SIGNED,ACTIVE,COMPLETED,CANCELLED"
        timestamp signed_by_school_date
        timestamp signed_by_vendor_date
        timestamp created_at
        timestamp updated_at
    }

    REVIEWS {
        long id PK
        long vendor_id FK
        long school_id FK
        long contract_id FK
        int rating
        text comment
        int quality_rating
        int delivery_rating
        int communication_rating
        int price_rating
        boolean would_recommend
        enum status "PUBLISHED,PENDING_REVIEW,REJECTED"
        timestamp created_at
        timestamp updated_at
    }

    VENDOR_PERFORMANCE_METRICS {
        long id PK
        long vendor_id FK "UK"
        int total_quotations
        int accepted_quotations
        int completed_contracts
        decimal on_time_delivery_rate
        decimal quality_score
        decimal responsiveness_score
        decimal compliance_score
        decimal overall_performance_score
        timestamp last_calculated_at
        timestamp created_at
        timestamp updated_at
    }

    RECOMMENDATIONS {
        long id PK
        long school_id FK
        long vendor_id FK
        decimal recommendation_score
        string recommendation_reason
        string algorithm_version
        timestamp created_at
    }

    NOTIFICATIONS {
        long id PK
        long user_id FK
        string title
        text message
        enum type "RFQ,QUOTATION,CONTRACT,REVIEW,SYSTEM"
        long related_entity_id
        string related_entity_type
        boolean is_read
        timestamp read_at
        enum status "PENDING,SENT,FAILED"
        timestamp created_at
        timestamp updated_at
    }

    AUDIT_LOGS {
        long id PK
        string entity_type
        long entity_id
        string action
        json old_values
        json new_values
        long user_id FK
        string ip_address
        timestamp created_at
    }
```
