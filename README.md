## Task Manager Application

This is a Spring Boot-based Task Management application with a comprehensive set of features for managing tasks and user authentication.

### Key Features:

#### Task Management
- Create, read, update, and delete tasks
- Task pagination and sorting capabilities
- Task data includes title, description, creation timestamp, and status
- Task validation for data integrity
- Caching mechanism for improved performance

#### Authentication & Security
- JWT-based authentication system
- Role-based access control (USER and ADMIN roles)
- Password encryption using BCrypt
- Custom user management system
- Secure REST endpoints

#### Content Filtering
- Integrated profanity filtering service
- Automatic content censoring for task descriptions
- External API integration for content validation

#### Technical Architecture
- Layered architecture with clear separation of concerns
- Repository pattern for data access
- Service layer for business logic
- RESTful API design
- Comprehensive error handling
- Data validation using annotations
- Spring Data JPA for database operations
- Lombok for reducing boilerplate code

#### Additional Features
- Automatic cache eviction scheduling
- Global exception handling
- Custom validation logic
- Configuration management
- REST template integration

This project demonstrates modern Java development practices using Spring Boot, including security implementation, caching strategies, and clean code architecture.


Architecture
This application follows a layered architecture pattern:
Controller Layer -> Service Layer -> Repository Layer -> Database

Additional components:
Custom validation layer
Exception handling layer
Security layer with JWT authentication
Caching mechanism
Profanity filtering service
Getting Started
Prerequisites
Java 17 or higher
Maven 3.6+
Database (H2, MySQL, PostgreSQL, etc.)


Security:
Passwords are encrypted using BCrypt
Role-based access control (USER/ADMIN)
JWT tokens expire after 5 minutes
CORS and CSRF protection configured
Input validation on all endpoints

Contributing:
Fork the repository
Create your feature branch (git checkout -b feature/AmazingFeature)
Commit your changes (git commit -m 'Add some AmazingFeature')
Push to the branch (git push origin feature/AmazingFeature)
Open a Pull Request
