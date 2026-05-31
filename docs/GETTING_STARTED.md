# Getting Started with UniformLink

## Prerequisites

Before you begin, ensure you have the following installed:
- Docker and Docker Compose (recommended)
- OR
  - Java 21 or higher
  - Node.js 20.x or higher
  - MySQL 8.0 or higher
  - Maven 3.9+

## Quick Start with Docker (Recommended)

### 1. Clone the repository
```bash
git clone https://github.com/yourusername/UniformLink.git
cd UniformLink
```

### 2. Start all services
```bash
cd docker
docker-compose up --build
```

The application will be available at:
- **Frontend**: http://localhost
- **Backend API**: http://localhost:8080/api
- **API Docs**: http://localhost:8080/api/swagger-ui.html
- **API JSON**: http://localhost:8080/api/v3/api-docs

### 3. Default Credentials

Admin User:
- Username: `admin`
- Password: `admin123` (Change in production!)

### 4. Test the API

```bash
# Register a new user
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "school1",
    "email": "school1@example.com",
    "password": "password123",
    "firstName": "John",
    "lastName": "Doe",
    "role": "SCHOOL"
  }'

# Login
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "school1",
    "password": "password123"
  }'
```

## Manual Setup (Without Docker)

### Backend Setup

#### 1. Database Setup

```bash
# Create database and user
mysql -u root -p < docs/database_schema.sql
```

#### 2. Configure Backend

Edit `backend/src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/uniformlink
spring.datasource.username=uniformlink_user
spring.datasource.password=uniformlink_password
app.jwt.secret=your_very_long_secret_key_here_min_256_bits
app.jwt.expiration=86400000
```

#### 3. Build and Run Backend

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

Backend will be available at: http://localhost:8080

### Frontend Setup

#### 1. Create Environment File

Create `frontend/.env`:

```env
VITE_API_URL=http://localhost:8080/api
```

#### 2. Install Dependencies

```bash
cd frontend
npm install
```

#### 3. Run Development Server

```bash
npm run dev
```

Frontend will be available at: http://localhost:5173

## Project Structure Overview

```
UniformLink/
├── backend/              # Java Spring Boot API
│   ├── src/
│   │   ├── main/java/com/uniformlink/
│   │   │   ├── common/    # Shared configs & utilities
│   │   │   └── modules/   # Feature modules
│   │   └── main/resources/
│   │       └── application.properties
│   └── pom.xml
├── frontend/            # React + TypeScript
│   ├── src/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── services/
│   │   ├── store/
│   │   └── types/
│   ├── package.json
│   └── tsconfig.json
├── docker/              # Docker configuration
│   ├── docker-compose.yml
│   ├── Dockerfile.backend
│   ├── Dockerfile.frontend
│   └── nginx.conf
└── docs/               # Documentation
```

## Key Features to Explore

### 1. Authentication
- JWT-based authentication
- Role-based access control (ADMIN, SCHOOL, VENDOR)
- Secure password hashing with BCrypt

### 2. RFQ Management
- Create and publish RFQs
- Track RFQ status
- Receive quotations from vendors

### 3. Quotation Management
- Submit quotations as vendor
- Compare quotations as school
- Accept/reject quotations

### 4. Contract Management
- Create contracts from quotations
- Digital contract signing
- Track contract lifecycle

### 5. Review System
- Leave reviews for vendors
- Track vendor ratings
- Manage reviews (admin)

### 6. Vendor Recommendations
- Algorithm-based vendor recommendations
- Performance-based scoring
- Tailored suggestions for schools

## Common Operations

### Create a School Account

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "myschool",
    "email": "admin@myschool.com",
    "password": "password123",
    "firstName": "School",
    "lastName": "Admin",
    "role": "SCHOOL"
  }'
```

### Create a Vendor Account

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "myvendor",
    "email": "info@myvendor.com",
    "password": "password123",
    "firstName": "Vendor",
    "lastName": "Owner",
    "role": "VENDOR"
  }'
```

### Create an RFQ (as School)

```bash
curl -X POST http://localhost:8080/api/rfq \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN" \
  -d '{
    "schoolId": 1,
    "title": "School Uniforms Supply",
    "description": "Request for 500 units of school uniforms",
    "quantity": 500,
    "unit": "units",
    "budgetRangeMin": 5000,
    "budgetRangeMax": 10000,
    "requiredDeliveryDate": "2024-03-01",
    "priority": "HIGH"
  }'
```

## Troubleshooting

### Port Already in Use

```bash
# Find and kill process using port 8080 (backend)
lsof -ti:8080 | xargs kill -9

# Find and kill process using port 3000 (frontend)
lsof -ti:3000 | xargs kill -9
```

### Database Connection Issues

```bash
# Verify MySQL is running
mysql -u uniformlink_user -p uniformlink_password -e "SELECT 1"

# Check application logs
docker-compose logs backend
```

### Frontend Not Loading

```bash
# Clear npm cache and reinstall
cd frontend
rm -rf node_modules package-lock.json
npm install
npm run dev
```

## Development Tips

### Useful Maven Commands

```bash
# Run with specific profile
mvn spring-boot:run -Dspring-boot.run.arguments=--spring.profiles.active=dev

# Run tests
mvn test

# Check dependencies
mvn dependency:tree
```

### Useful npm Commands

```bash
# Type check
npm run type-check

# Lint code
npm run lint

# Build for production
npm run build

# Preview production build
npm run preview
```

### Enable Debug Logging

In `application.properties`:

```properties
logging.level.com.uniformlink=DEBUG
logging.level.org.springframework.security=DEBUG
logging.level.org.hibernate.SQL=DEBUG
```

## Next Steps

1. **Explore the API Documentation**
   - Visit http://localhost:8080/api/swagger-ui.html
   - Try out the endpoints

2. **Review the Database Schema**
   - Check `docs/database_schema.sql`
   - Understand the entity relationships

3. **Understand the Code Structure**
   - Read through the modules
   - Check service and controller implementations

4. **Customize Configuration**
   - Update JWT secret in production
   - Configure email sending
   - Set up logging

5. **Extend Functionality**
   - Add new endpoints
   - Implement business logic
   - Create frontend components

## Support & Documentation

- **API Documentation**: http://localhost:8080/api/swagger-ui.html
- **REST API Design**: See `docs/REST_API_DESIGN.md`
- **Database Schema**: See `docs/database_schema.sql`
- **Entity Relationships**: See `docs/ENTITY_RELATIONSHIP_DIAGRAM.md`

## Production Deployment

See `docs/DEPLOYMENT.md` for detailed production deployment instructions.
