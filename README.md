# UniformLink - B2B Procurement Platform for School Uniforms

UniformLink is a comprehensive B2B procurement platform designed to streamline the process of school uniform vendor discovery, quotation management, and vendor selection.

## Project Structure

```
UniformLink/
├── backend/                 # Java Spring Boot Backend
│   ├── src/main/java/
│   │   └── com/uniformlink/
│   │       ├── common/      # Common configurations, utilities, exceptions
│   │       └── modules/     # Feature modules
│   ├── src/main/resources/  # Configuration files
│   └── pom.xml             # Maven dependencies
├── frontend/               # React + TypeScript Frontend
│   ├── src/
│   │   ├── components/    # React components
│   │   ├── pages/         # Page components
│   │   ├── services/      # API services
│   │   ├── store/         # Redux store
│   │   ├── hooks/         # Custom hooks
│   │   ├── types/         # TypeScript types
│   │   └── utils/         # Utility functions
│   └── package.json       # NPM dependencies
├── docker/               # Docker configurations
│   ├── Dockerfile.backend
│   ├── Dockerfile.frontend
│   ├── docker-compose.yml
│   └── nginx.conf
└── docs/                 # Documentation
    └── database_schema.sql
```

## Backend Modules

### 1. Authentication Module
- User registration and login
- JWT token generation and validation
- Role-based access control

### 2. User Module
- User profile management
- User status management
- Permission management

### 3. School Module
- School registration and profile
- School information management
- RFQ creation and management

### 4. Vendor Module
- Vendor registration and profile
- Vendor verification
- Performance metrics tracking
- Rating and review management

### 5. RFQ Module (Request for Quotation)
- RFQ creation and publishing
- RFQ status tracking
- RFQ filtering and searching

### 6. Quotation Module
- Quotation submission by vendors
- Quotation comparison
- Quotation acceptance/rejection

### 7. Contract Module
- Contract creation from accepted quotations
- Contract signing and tracking
- Contract lifecycle management

### 8. Review Module
- Review and rating submission
- Vendor reputation management
- Review moderation

### 9. Notification Module
- Real-time notifications
- Email notifications
- Notification preferences

### 10. Recommendation Engine Module
- Vendor recommendations based on criteria
- Performance-based scoring
- Recommendation algorithms

## Technology Stack

### Backend
- **Language**: Java 21
- **Framework**: Spring Boot 3
- **Database**: MySQL 8
- **Authentication**: JWT (JSON Web Tokens)
- **API Documentation**: Swagger/OpenAPI 3.0
- **Build Tool**: Maven

### Frontend
- **Framework**: React 18
- **Language**: TypeScript
- **State Management**: Redux Toolkit
- **Data Fetching**: React Query
- **Styling**: Tailwind CSS
- **Build Tool**: Vite

### DevOps
- **Containerization**: Docker
- **Orchestration**: Docker Compose
- **Web Server**: Nginx

## Getting Started

### Prerequisites
- Docker and Docker Compose
- Java 21
- Node.js 20+
- MySQL 8

### Running with Docker

```bash
cd docker
docker-compose up --build
```

The application will be available at:
- Frontend: http://localhost
- Backend API: http://localhost:8080/api
- API Documentation: http://localhost:8080/api/swagger-ui.html

### Running Locally

#### Backend Setup
```bash
cd backend
mvn clean install
mvn spring-boot:run
```

#### Frontend Setup
```bash
cd frontend
npm install
npm run dev
```

## Database Setup

1. Create MySQL database:
```sql
mysql -u root -p < docs/database_schema.sql
```

2. Update `application.properties` with your database credentials

## API Documentation

API documentation is available at:
- Swagger UI: `http://localhost:8080/api/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/api/v3/api-docs`

## Authentication

The application uses JWT-based authentication. To authenticate:

1. Register a new user: `POST /api/auth/register`
2. Login: `POST /api/auth/login`
3. Include the token in requests: `Authorization: Bearer {token}`

## Environment Variables

### Backend (application.properties)
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/uniformlink
spring.datasource.username=uniformlink_user
spring.datasource.password=uniformlink_password
app.jwt.secret=your_secret_key
app.jwt.expiration=86400000
```

### Frontend (.env)
```env
VITE_API_URL=http://localhost:8080/api
```

## Project Features

- ✅ User Authentication & Authorization
- ✅ Role-Based Access Control (ADMIN, SCHOOL, VENDOR)
- ✅ School Registration & Profile Management
- ✅ Vendor Registration & Verification
- ✅ RFQ Management
- ✅ Quotation Management
- ✅ Contract Management
- ✅ Review & Rating System
- ✅ Vendor Recommendation Engine
- ✅ Notification System
- ✅ RESTful API with Swagger Documentation
- ✅ JWT Authentication
- ✅ Global Exception Handling
- ✅ Pagination Support
- ✅ Input Validation
- ✅ Audit Logging
- ✅ Docker Support

## Directory Structure Details

### Backend Package Structure
```
com.uniformlink/
├── common/
│   ├── audit/              # Audit entity and listeners
│   ├── config/             # Spring configurations
│   ├── exception/          # Exception handlers
│   ├── security/           # JWT and security config
│   └── util/               # Utility classes
└── modules/
    ├── authentication/     # Auth module
    ├── user/              # User module
    ├── school/            # School module
    ├── vendor/            # Vendor module
    ├── rfq/               # RFQ module
    ├── quotation/         # Quotation module
    ├── contract/          # Contract module
    ├── review/            # Review module
    ├── notification/      # Notification module
    └── recommendation/    # Recommendation module
```

Each module contains:
- `controller/` - REST endpoints
- `service/` - Business logic
- `repository/` - Data access layer
- `entity/` - JPA entities
- `dto/` - Data transfer objects
- `mapper/` - DTO mappers

## Contributing

1. Create a feature branch
2. Make your changes
3. Commit with clear messages
4. Push and create a pull request

## License

This project is licensed under the MIT License - see LICENSE file for details.

## Support

For support, email support@uniformlink.com or create an issue in the repository.
