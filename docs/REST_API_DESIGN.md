# UniformLink - REST API Design

## Authentication Endpoints

### POST /api/auth/register
Register a new user
```json
{
  "username": "string",
  "email": "string",
  "password": "string",
  "firstName": "string",
  "lastName": "string",
  "phoneNumber": "string",
  "role": "ADMIN|SCHOOL|VENDOR"
}
```

### POST /api/auth/login
User login
```json
{
  "username": "string",
  "password": "string"
}
```

Response:
```json
{
  "accessToken": "jwt_token",
  "refreshToken": "refresh_token",
  "user": { /* User object */ },
  "expiresIn": 86400000
}
```

### GET /api/auth/me
Get current authenticated user (Requires JWT token)

---

## School Endpoints

### GET /api/schools
List all schools with pagination

### GET /api/schools/{id}
Get school details by ID

### POST /api/schools
Create a new school profile (Role: SCHOOL)

### PUT /api/schools/{id}
Update school profile (Role: SCHOOL)

### DELETE /api/schools/{id}
Delete school profile (Role: ADMIN)

---

## Vendor Endpoints

### GET /api/vendors
List all vendors with pagination

### GET /api/vendors/{id}
Get vendor details by ID

### GET /api/vendors/verified
Get verified vendors only

### POST /api/vendors
Create a new vendor profile (Role: VENDOR)

### PUT /api/vendors/{id}
Update vendor profile (Role: VENDOR)

### DELETE /api/vendors/{id}
Delete vendor profile (Role: ADMIN)

---

## RFQ Endpoints

### GET /api/rfq
List all RFQs with pagination

### GET /api/rfq/{id}
Get RFQ details by ID

### POST /api/rfq
Create a new RFQ (Role: SCHOOL)

### PUT /api/rfq/{id}
Update RFQ (Role: SCHOOL)

### DELETE /api/rfq/{id}
Delete RFQ (Role: SCHOOL)

### GET /api/rfq/{id}/quotations
Get all quotations for an RFQ

---

## Quotation Endpoints

### GET /api/quotations
List all quotations with pagination

### GET /api/quotations/{id}
Get quotation details by ID

### POST /api/quotations
Submit a new quotation (Role: VENDOR)

### PUT /api/quotations/{id}
Update quotation (Role: VENDOR)

### DELETE /api/quotations/{id}
Delete quotation (Role: VENDOR)

### POST /api/quotations/{id}/accept
Accept a quotation (Role: SCHOOL)

### POST /api/quotations/{id}/reject
Reject a quotation (Role: SCHOOL)

---

## Contract Endpoints

### GET /api/contracts
List all contracts with pagination

### GET /api/contracts/{id}
Get contract details by ID

### POST /api/contracts
Create contract from quotation (Role: SCHOOL)

### PUT /api/contracts/{id}
Update contract (Role: SCHOOL/VENDOR)

### DELETE /api/contracts/{id}
Delete contract (Role: ADMIN)

### POST /api/contracts/{id}/sign-school
Sign contract by school (Role: SCHOOL)

### POST /api/contracts/{id}/sign-vendor
Sign contract by vendor (Role: VENDOR)

---

## Review Endpoints

### GET /api/reviews
List all reviews with pagination

### GET /api/reviews/{id}
Get review details by ID

### GET /api/vendors/{id}/reviews
Get all reviews for a vendor

### POST /api/reviews
Create a new review (Role: SCHOOL)

### PUT /api/reviews/{id}
Update review (Role: SCHOOL)

### DELETE /api/reviews/{id}
Delete review (Role: ADMIN)

### POST /api/reviews/{id}/publish
Publish a review (Role: ADMIN)

---

## Notification Endpoints

### GET /api/notifications
Get notifications for current user

### GET /api/notifications/unread-count
Get count of unread notifications

### PUT /api/notifications/{id}/read
Mark notification as read

### PUT /api/notifications/read-all
Mark all notifications as read

### DELETE /api/notifications/{id}
Delete notification

---

## Recommendation Endpoints

### GET /api/recommendations
Get recommendations with pagination

### GET /api/recommendations/school/{schoolId}
Get recommendations for a school

### POST /api/recommendations/generate
Generate recommendations (Role: ADMIN)

---

## Admin Endpoints

### GET /api/admin/dashboard
Get admin dashboard data

### GET /api/admin/users
List all users

### PUT /api/admin/users/{id}/status
Update user status

### GET /api/admin/vendors/pending
Get pending vendor verifications

### PUT /api/admin/vendors/{id}/verify
Verify vendor

### GET /api/admin/reviews/pending
Get pending reviews for moderation

---

## Error Response Format

All error responses follow this format:

```json
{
  "status": 400,
  "message": "Error message",
  "timestamp": "2024-01-15T10:30:00",
  "path": "/api/endpoint",
  "validationErrors": {
    "fieldName": "Field error message"
  }
}
```

## HTTP Status Codes

- **200**: OK - Request successful
- **201**: Created - Resource created successfully
- **400**: Bad Request - Invalid request data
- **401**: Unauthorized - Missing or invalid authentication
- **403**: Forbidden - Insufficient permissions
- **404**: Not Found - Resource not found
- **500**: Internal Server Error - Server error
- **503**: Service Unavailable - Server maintenance

## Authentication

All protected endpoints require JWT token in Authorization header:
```
Authorization: Bearer {jwt_token}
```

## Pagination

List endpoints support pagination with query parameters:
- `page`: Page number (0-indexed), default: 0
- `size`: Page size, default: 20
- `sort`: Sort field and direction, default: createdAt,desc

Example: `/api/vendors?page=0&size=20&sort=averageRating,desc`

## Rate Limiting

Rate limiting is applied per user:
- 100 requests per minute for non-authenticated users
- 1000 requests per minute for authenticated users
