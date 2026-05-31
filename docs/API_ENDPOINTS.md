# API Endpoints Summary

## Authentication (Public)
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login and get JWT token
- `GET /api/auth/me` - Get current user details

## Schools (Role: SCHOOL)
- `GET /api/schools` - List all schools (paginated)
- `GET /api/schools/{id}` - Get school by ID
- `POST /api/schools` - Create school profile
- `PUT /api/schools/{id}` - Update school profile
- `DELETE /api/schools/{id}` - Delete school profile (ADMIN only)

## Vendors (Role: VENDOR)
- `GET /api/vendors` - List all vendors (paginated)
- `GET /api/vendors/{id}` - Get vendor by ID
- `GET /api/vendors/verified` - Get verified vendors only
- `POST /api/vendors` - Create vendor profile
- `PUT /api/vendors/{id}` - Update vendor profile
- `DELETE /api/vendors/{id}` - Delete vendor (ADMIN only)

## RFQs
- `GET /api/rfq` - List all RFQs (paginated)
- `GET /api/rfq/{id}` - Get RFQ by ID
- `POST /api/rfq` - Create RFQ (SCHOOL only)
- `PUT /api/rfq/{id}` - Update RFQ (SCHOOL only)
- `DELETE /api/rfq/{id}` - Delete RFQ (SCHOOL only)
- `GET /api/rfq/{id}/quotations` - Get quotations for RFQ

## Quotations
- `GET /api/quotations` - List all quotations (paginated)
- `GET /api/quotations/{id}` - Get quotation by ID
- `POST /api/quotations` - Submit quotation (VENDOR only)
- `PUT /api/quotations/{id}` - Update quotation (VENDOR only)
- `DELETE /api/quotations/{id}` - Delete quotation (VENDOR only)
- `POST /api/quotations/{id}/accept` - Accept quotation (SCHOOL only)
- `POST /api/quotations/{id}/reject` - Reject quotation (SCHOOL only)

## Contracts
- `GET /api/contracts` - List all contracts (paginated)
- `GET /api/contracts/{id}` - Get contract by ID
- `POST /api/contracts` - Create contract (SCHOOL only)
- `PUT /api/contracts/{id}` - Update contract
- `DELETE /api/contracts/{id}` - Delete contract (ADMIN only)
- `POST /api/contracts/{id}/sign-school` - Sign by school (SCHOOL only)
- `POST /api/contracts/{id}/sign-vendor` - Sign by vendor (VENDOR only)

## Reviews
- `GET /api/reviews` - List all reviews (paginated)
- `GET /api/reviews/{id}` - Get review by ID
- `GET /api/vendors/{id}/reviews` - Get vendor reviews
- `POST /api/reviews` - Create review (SCHOOL only)
- `PUT /api/reviews/{id}` - Update review (SCHOOL only)
- `DELETE /api/reviews/{id}` - Delete review (ADMIN only)
- `POST /api/reviews/{id}/publish` - Publish review (ADMIN only)

## Notifications
- `GET /api/notifications` - Get user notifications
- `GET /api/notifications/unread-count` - Get unread count
- `PUT /api/notifications/{id}/read` - Mark as read
- `PUT /api/notifications/read-all` - Mark all as read
- `DELETE /api/notifications/{id}` - Delete notification

## Recommendations
- `GET /api/recommendations` - List recommendations (paginated)
- `GET /api/recommendations/school/{schoolId}` - Get for school
- `POST /api/recommendations/generate` - Generate (ADMIN only)

## Admin
- `GET /api/admin/dashboard` - Admin dashboard (ADMIN only)
- `GET /api/admin/users` - List all users (ADMIN only)
- `PUT /api/admin/users/{id}/status` - Update user status (ADMIN only)
- `GET /api/admin/vendors/pending` - Pending vendors (ADMIN only)
- `PUT /api/admin/vendors/{id}/verify` - Verify vendor (ADMIN only)
- `GET /api/admin/reviews/pending` - Pending reviews (ADMIN only)
