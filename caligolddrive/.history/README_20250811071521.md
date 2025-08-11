# CaliGoldDrive Backend

A comprehensive Spring Boot backend application for CaliGoldDrive, a premium car rental and transportation service.

## 🚀 Features

- **User Management**: Complete user registration, authentication, and profile management
- **Vehicle Management**: Fleet management with detailed vehicle information and availability
- **Booking System**: Advanced booking system with real-time availability
- **Service Management**: Dynamic service offerings with pricing and descriptions
- **Review System**: Customer review and rating system
- **Admin Dashboard**: Comprehensive admin panel for business management
- **File Management**: Image upload and management with Cloudinary integration
- **Security**: JWT-based authentication with role-based access control
- **API Documentation**: OpenAPI/Swagger documentation

## 🛠️ Technology Stack

- **Framework**: Spring Boot 3.x
- **Database**: PostgreSQL with Flyway migrations
- **Security**: Spring Security with JWT
- **File Storage**: Cloudinary
- **Documentation**: OpenAPI 3.0
- **Build Tool**: Maven

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.6+
- PostgreSQL 12+
- Cloudinary account (for image storage)

## 🔧 Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/Ahmad-Al3arja/caligolddrive-backend.git
   cd caligolddrive-backend
   ```

2. **Configure the database**
   - Create a PostgreSQL database
   - Update `application.yml` with your database credentials

3. **Configure Cloudinary**
   - Update `application.yml` with your Cloudinary credentials

4. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

## 📚 API Documentation

Once the application is running, you can access the API documentation at:
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`

## 🏗️ Project Structure

```
src/main/java/com/caligolddrive/caligolddrive/
├── config/          # Configuration classes
├── controller/      # REST controllers
├── dto/            # Data Transfer Objects
├── entity/         # JPA entities
├── repository/     # Data access layer
├── service/        # Business logic
├── security/       # Security configuration
└── util/           # Utility classes
```

## 🔐 Security

The application uses JWT-based authentication with the following roles:
- **USER**: Regular customer access
- **ADMIN**: Administrative access

## 📝 Environment Variables

Create an `application.yml` file with the following configuration:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/caligolddrive
    username: your_username
    password: your_password
  
cloudinary:
  cloud-name: your_cloud_name
  api-key: your_api_key
  api-secret: your_api_secret

jwt:
  secret: your_jwt_secret
  expiration: 86400000
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📄 License

This project is licensed under the MIT License.

## 👨‍💻 Developer

**Ahmad Al3arja**
- GitHub: [@Ahmad-Al3arja](https://github.com/Ahmad-Al3arja)

## 🚗 About CaliGoldDrive

CaliGoldDrive is a premium car rental and transportation service offering luxury vehicles, airport transfers, and personalized transportation solutions in California.
