# Instagram Backend Application

<div align="center">
  <h1>📸 Instagram Backend Application</h1>
  <p>
    <strong>A secure, scalable Instagram clone backend built with Spring Boot 3</strong><br>
    Featuring user management, content creation, social interactions, and admin moderation
  </p>
  <img src="https://img.shields.io/badge/Java-21-orange?style=flat-square&logo=java" alt="Java 21">
  <img src="https://img.shields.io/badge/Spring%20Boot-3.1.4-brightgreen?style=flat-square&logo=spring-boot" alt="Spring Boot">
  <img src="https://img.shields.io/badge/MySQL-8.0-blue?style=flat-square&logo=mysql" alt="MySQL">
  <img src="https://img.shields.io/badge/Maven-3.8-red?style=flat-square&logo=apache-maven" alt="Maven">
  <img src="https://img.shields.io/badge/License-GPLv3-blue?style=flat-square" alt="License">
  </p>
</div>

## 🚀 Features

### 🎯 Core Functionality
- **👤 User Management**: Sign up, sign in, sign out with email-based token authentication
- **📝 Content Creation**: Create, view, and delete posts with rich metadata
- **💬 Social Interactions**: Comment, like, and follow/unfollow users
- **📧 Email Integration**: Gmail SMTP for token delivery using App Passwords

### 🛡️ Admin Features
- **📊 System Statistics**: Real-time metrics (users, posts, comments, likes, follows)
- **👥 User Management**: View all users, update roles, delete users
- **🔧 Content Moderation**: Delete any post/comment with audit logging
- **🔐 Role-Based Access**: Secure admin-only endpoints with authentication

### 🔒 Security & Quality
- **🔑 Token-Based Auth**: UUID tokens with email delivery
- **👥 Role-Based Authorization**: USER vs ADMIN role enforcement
- **📋 Audit Logging**: All admin actions logged with timestamps
- **✅ Input Validation**: Jakarta validation constraints
- **🔐 Password Encryption**: MD5 hashing for user passwords
- **🗄️ Database Security**: JPA/Hibernate with MySQL integration

## 🛠️ Tech Stack

| Technology | Version | Description |
|------------|---------|-------------|
| **Java** | 21 | Core programming language |
| **Spring Boot** | 3.1.4 | Application framework |
| **Spring Data JPA** | 3.1.4 | Database abstraction layer |
| **Hibernate** | 6.2.9 | ORM implementation |
| **MySQL** | 8.0+ | Database server |
| **Spring Boot Mail** | 3.1.4 | Email functionality |
| **SpringDoc OpenAPI** | 2.2.0 | API documentation |
| **Lombok** | 1.18.30 | Boilerplate reduction |
| **Maven** | 3.8+ | Build tool |

## 📋 Prerequisites

- **Java 21** or higher
- **MySQL 8.0** or higher
- **Maven 3.8** or higher
- **Gmail Account** with App Password enabled

## 🚀 Quick Start

### 1. Database Setup
```sql
CREATE DATABASE InstaBackend;
```

### 2. Configuration
Update `src/main/resources/application.properties`:

```properties
# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/InstaBackend?autoReconnect=true&useSSL=false&createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=update
spring.jpa.properties.hibernate.show_sql=true
spring.jpa.properties.hibernate.format_sql=true

# Gmail SMTP (use App Password)
spring.mail.username=your-email@gmail.com
spring.mail.password=your-gmail-app-password
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
```

### 3. Run Application
```bash
./mvnw spring-boot:run
```

### 4. Access API
- **Swagger UI**: http://localhost:8080/swagger-ui/index.html
- **OpenAPI Docs**: http://localhost:8080/v3/api-docs

## 📚 API Documentation

### 🔐 Authentication
All protected endpoints require `email` and `token` parameters:
```bash
# Example: Protected API call
curl -X POST "http://localhost:8080/post?email=user@example.com&token=uuid-token" \
  -H "Content-Type: application/json" \
  -d '{"postContent":"Hello World","postCaption":"My Post"}'
```

### 👤 User Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/user/signup` | User registration |
| `POST` | `/user/signIn` | User authentication (email token sent) |
| `DELETE` | `/user/signOut` | User sign out (requires token) |
| `POST` | `/post` | Create post (requires authentication) |
| `POST` | `/comment` | Add comment (requires authentication + postId) |
| `POST` | `/like` | Like post (requires authentication + postId) |
| `GET` | `/like/count/post/{postId}` | Get like count (requires authentication) |
| `POST` | `/follow` | Follow user (requires authentication) |

### 🛡️ Admin Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/admin/stats` | System statistics (requires admin token) |
| `GET` | `/admin/users` | List all users (requires admin token) |
| `DELETE` | `/admin/user/{userId}` | Delete user (requires admin token) |
| `DELETE` | `/admin/post/{postId}` | Delete any post (requires admin token) |
| `DELETE` | `/admin/comment/{commentId}` | Delete any comment (requires admin token) |
| `PUT` | `/admin/user/{userId}/role` | Update user role (requires admin token) |
| `GET` | `/admin/content/recent` | Recent content overview (requires admin token) |

## 🔐 Authentication Flow

```mermaid
sequenceDiagram
    participant User
    participant API
    participant Email
    participant DB

    User->>API: POST /user/signup
    API->>DB: Create user account
    DB-->>API: User created
    API-->>User: Registration successful

    User->>API: POST /user/signIn
    API->>DB: Validate credentials
    DB-->>API: User valid
    API->>DB: Create auth token
    API->>Email: Send token via email
    Email-->>User: Token received

    User->>API: Protected API (with token)
    API->>DB: Validate token
    DB-->>API: Token valid
    API-->>User: API response
```

## 📦 Project Structure

```
src/main/java/com/project/application/InstagramBackend/
├── 📂 Controller/          # REST endpoints
│   ├── UserController.java     # User operations
│   └── AdminController.java    # Admin operations
├── 📂 Service/             # Business logic
│   ├── UserService.java        # User business logic
│   ├── PostService.java        # Post business logic
│   ├── CommentService.java     # Comment business logic
│   ├── LikeService.java        # Like business logic
│   ├── FollowService.java      # Follow business logic
│   ├── AuthenticationService.java # Token management
│   └── emailUtility/           # Email handling
├── 📂 Model/               # JPA entities
│   ├── User.java              # User entity
│   ├── Post.java              # Post entity
│   ├── Comment.java           # Comment entity
│   ├── Like.java              # Like entity
│   ├── Follow.java            # Follow entity
│   └── AuthenticationToken.java # Token entity
├── 📂 Repository/          # Data access layer
│   ├── IUserRepo.java         # User repository
│   ├── IPostRepo.java         # Post repository
│   ├── ICommentRepo.java      # Comment repository
│   ├── ILikeRepo.java         # Like repository
│   └── IFollowRepo.java       # Follow repository
└── 📂 dto/                 # Data transfer objects
    ├── SignInInput.java       # Sign-in request
    └── SignUpOutput.java      # Sign-up response
```

## 🧪 Testing

### Run Tests
```bash
./mvnw test
```

### Manual Testing Examples

#### User Registration
```bash
curl -X POST http://localhost:8080/user/signup \
  -H "Content-Type: application/json" \
  -d '{
    "userName":"Test User",
    "userHandle":"testuser",
    "userEmail":"test@example.com",
    "userPassword":"Test@12345",
    "gender":"MALE",
    "accountType":"PUBLIC"
  }'
```

#### User Authentication
```bash
curl -X POST http://localhost:8080/user/signIn \
  -H "Content-Type: application/json" \
  -d '{"email":"test@example.com","password":"Test@12345"}'
```

#### Create Post (with token)
```bash
curl -X POST "http://localhost:8080/post?email=test@example.com&token=your-token" \
  -H "Content-Type: application/json" \
  -d '{
    "postContent":"My first post",
    "postCaption":"Hello World",
    "postLocation":"Earth"
  }'
```

## 🔧 Configuration Notes

### 📧 Gmail App Password Setup
1. Enable 2-factor authentication on Gmail
2. Generate App Password: Google Account → Security → App Passwords
3. Use App Password in `application.properties` (not regular password)

### 🗄️ Database Schema
- **Auto-created** by Hibernate with `ddl-auto=update`
- **Tables**: `user`, `post`, `post_comment`, `post_like`, `follow`, `authentication_token`
- **Relationships**: Proper foreign key constraints with cascade handling

## 🚀 Deployment

### 🐳 Docker Support
```dockerfile
FROM openjdk:21-jdk-slim
COPY target/Instagram-Backend-Project-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

### 🌐 Production Considerations
- **Environment Variables**: Use for sensitive credentials
- **Database Pooling**: Configure HikariCP for production
- **HTTPS**: Enable SSL/TLS in production
- **Logging**: Set up proper logging and monitoring
- **Rate Limiting**: Consider implementing API rate limits

### 📊 Monitoring & Logging
- **Application Logs**: Monitor for errors and admin actions
- **Database Performance**: Monitor connection pool usage
- **Email Delivery**: Monitor Gmail SMTP success rates
- **API Performance**: Monitor response times and error rates

## 📈 API Usage Examples

### Complete User Flow
```bash
# 1. Register user
curl -X POST http://localhost:8080/user/signup \
  -H "Content-Type: application/json" \
  -d '{"userName":"John Doe","userHandle":"johndoe","userEmail":"john@example.com","userPassword":"Password123","gender":"MALE","accountType":"PUBLIC"}'

# 2. Sign in (check email for token)
curl -X POST http://localhost:8080/user/signIn \
  -H "Content-Type: application/json" \
  -d '{"email":"john@example.com","password":"Password123"}'

# 3. Create post (with token from email)
curl -X POST "http://localhost:8080/post?email=john@example.com&token=uuid-token" \
  -H "Content-Type: application/json" \
  -d '{"postContent":"My first post","postCaption":"Hello Instagram","postLocation":"San Francisco"}'

# 4. Add comment
curl -X POST "http://localhost:8080/comment?postId=1&commenterEmail=john@example.com&commenterToken=uuid-token" \
  -H "Content-Type: application/json" \
  -d '{"commentBody":"Nice post!"}'

# 5. Like post
curl -X POST "http://localhost:8080/like?postId=1&likeEmail=john@example.com&likerToken=uuid-token" \
  -H "Content-Type: application/json" \
  -d '{}'

# 6. Get like count
curl -X GET "http://localhost:8080/like/count/post/1?userEmail=john@example.com&userToken=uuid-token"

# 7. Sign out
curl -X DELETE "http://localhost:8080/user/signOut?email=john@example.com&token=uuid-token"
```

### Admin Operations
```bash
# Get system statistics
curl -X GET "http://localhost:8080/admin/stats?email=admin@example.com&token=admin-token"

# List all users
curl -X GET "http://localhost:8080/admin/users?email=admin@example.com&token=admin-token"

# Update user role
curl -X PUT "http://localhost:8080/admin/user/1/role?email=admin@example.com&token=admin-token&newRole=ADMIN"

# Delete user
curl -X DELETE "http://localhost:8080/admin/user/2?email=admin@example.com&token=admin-token"
```

## 🔒 Security Features

### 🛡️ Authentication & Authorization
- **Token-Based Authentication**: UUID tokens with email delivery
- **Role-Based Access Control**: USER vs ADMIN roles
- **Session Management**: Token invalidation on sign out
- **Audit Logging**: All admin actions logged with timestamps

### 🔐 Data Protection
- **Password Encryption**: MD5 hashing for user passwords
- **Input Validation**: Jakarta validation constraints on all inputs
- **SQL Injection Prevention**: JPA/Hibernate parameterized queries
- **CSRF Protection**: Token-based API calls

## 📄 License

This project is licensed under the **GNU General Public License v3.0**. See the [LICENSE](LICENSE) file for details.

> ⚠️ **Educational Use Only**: This is a learning project demonstrating Spring Boot best practices, REST API design, and secure authentication patterns. Please ensure compliance with Instagram's terms of service when deploying publicly.

## 👤 Author

**Atul Kumar Upadhyay**  
📧 Email: [atulupa12345@gmail.com](mailto:atulupa12345@gmail.com)  
🔗 GitHub: [Upadhyay123a](https://github.com/Upadhyay123a)

---

<div align="center">
  <p>
    <strong>🌟 If you find this project helpful, please give it a star! 🌟</strong>
  </p>
  <p>
    <em>Built with ❤️ using Spring Boot 3 and modern Java practices</em>
  </p>
</div>
