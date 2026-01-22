# 🚀 Instagram Backend - GitHub Deployment Guide

## 📋 Pre-Deployment Checklist

### ✅ Completed
- [x] **Sensitive Data Secured**: App password removed from `application.properties`
- [x] **Environment Variables**: Created `.env.example` template
- [x] **Unnecessary Files**: Removed Admin entity, repository, and service
- [x] **Professional README**: Complete documentation with examples
- [x] **Author Attribution**: Updated to "Atul Kumar Upadhyay"
- [x] **License Updated**: Copyright information corrected
- [x] **Git Ignore**: Enhanced to exclude sensitive files

## 🔐 Security Configuration

### Environment Variables Setup
1. **Copy the template**:
   ```bash
   cp .env.example .env
   ```

2. **Update `.env` with your credentials**:
   ```env
   # Database Configuration
   MYSQL_PASSWORD=your_mysql_password
   MYSQL_URL=jdbc:mysql://localhost:3306/InstaBackend?autoReconnect=true&useSSL=false&createDatabaseIfNotExist=true

   # Gmail SMTP Configuration
   GMAIL_USERNAME=your-email@gmail.com
   GMAIL_PASSWORD=your_gmail_app_password

   # Application Settings
   SPRING_PROFILES_ACTIVE=prod
   ```

### Application Properties
- **`application.properties`**: Uses environment variables (secure)
- **`application-example.properties`**: Template with examples
- **`.env`**: Your local credentials (gitignored)

## 🚀 GitHub Deployment Steps

### 1. Initialize Git Repository
```bash
git init
git add .
git commit -m "Initial commit: Instagram Backend with Admin features"
git branch -M main
```

### 2. Create GitHub Repository
1. Go to GitHub → Create new repository
2. Name: `instagram-backend-application`
3. Description: `Secure Instagram clone backend with Spring Boot 3`
4. Choose Public/Private
5. Initialize with README (skip - we have one)

### 3. Push to GitHub
```bash
git remote add origin https://github.com/your-username/instagram-backend-application.git
git push -u origin main
```

### 4. Configure GitHub Secrets (for CI/CD)
In GitHub repository → Settings → Secrets and variables → Actions:
- `MYSQL_PASSWORD`: Your database password
- `GMAIL_USERNAME`: Your Gmail address
- `GMAIL_PASSWORD`: Your Gmail App Password

## 📦 Production Deployment Options

### Option 1: Local Deployment
```bash
# 1. Set environment variables
export MYSQL_PASSWORD=your_password
export GMAIL_USERNAME=your-email@gmail.com
export GMAIL_PASSWORD=your-app-password

# 2. Run the application
./mvnw spring-boot:run
```

### Option 2: Docker Deployment
```dockerfile
FROM openjdk:21-jdk-slim
COPY target/Instagram-Backend-Project-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

```bash
# Build and run with Docker
docker build -t instagram-backend .
docker run -p 8080:8080 \
  -e MYSQL_PASSWORD=your_password \
  -e GMAIL_USERNAME=your-email@gmail.com \
  -e GMAIL_PASSWORD=your-app-password \
  instagram-backend
```

### Option 3: Cloud Deployment (Heroku Example)
```bash
# Install Heroku CLI
# Create app
heroku create your-app-name

# Set environment variables
heroku config:set MYSQL_PASSWORD=your_password
heroku config:set GMAIL_USERNAME=your-email@gmail.com
heroku config:set GMAIL_PASSWORD=your-app-password

# Deploy
git push heroku main
```

## 🔧 Configuration Files

### `.env.example` (Template)
```env
# Environment Variables for Instagram Backend Application
# Copy this file to .env and update with your actual values

# Database Configuration
MYSQL_PASSWORD=your_mysql_password
MYSQL_URL=jdbc:mysql://localhost:3306/InstaBackend?autoReconnect=true&useSSL=false&createDatabaseIfNotExist=true

# Gmail SMTP Configuration
GMAIL_USERNAME=your-email@gmail.com
GMAIL_PASSWORD=your_gmail_app_password

# Application Settings
SPRING_PROFILES_ACTIVE=prod
```

### `application.properties` (Secure)
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/InstaBackend?autoReconnect=true&useSSL=false&createDatabaseIfNotExist=true
spring.datasource.username=root
spring.datasource.password=${MYSQL_PASSWORD}
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.hibernate.ddl-auto=update

spring.jpa.properties.hibernate.show_sql=true
spring.jpa.properties.hibernate.use_sql_comments=true
spring.jpa.properties.hibernate.format_sql=true

# Gmail SMTP (use App Password, not regular password)
spring.mail.username=${GMAIL_USERNAME}
spring.mail.password=${GMAIL_PASSWORD}
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
```

## 📊 What's Included in Repository

### ✅ Essential Files
- **`README.md`**: Professional documentation
- **`LICENSE`**: GPL v3 license with correct author
- **`.gitignore`**: Comprehensive ignore rules
- **`.env.example`**: Environment variable template
- **`application.properties`**: Secure configuration
- **`application-example.properties`**: Configuration examples
- **`DEPLOYMENT.md`**: Detailed deployment guide

### ✅ Source Code Structure
```
src/main/java/com/project/application/InstagramBackend/
├── Controller/          # REST endpoints
│   ├── UserController.java
│   └── AdminController.java
├── Service/             # Business logic
├── Model/               # JPA entities
├── Repository/          # Data access layer
└── dto/                 # Data transfer objects
```

### ❌ Removed Files
- **`Admin.java`**: Unused entity
- **`IAdminRepo.java`**: Unused repository
- **`AdminService.java`**: Unused service
- **Sensitive credentials**: Moved to environment variables

## 🌐 API Access After Deployment

### Local Development
- **Swagger UI**: http://localhost:8080/swagger-ui/index.html
- **OpenAPI Docs**: http://localhost:8080/v3/api-docs

### Production
- **Swagger UI**: https://your-domain.com/swagger-ui/index.html
- **OpenAPI Docs**: https://your-domain.com/v3/api-docs

## 🔍 Testing After Deployment

### Health Check
```bash
curl http://localhost:8080/actuator/health
```

### API Test
```bash
# Test user registration
curl -X POST http://localhost:8080/user/signup \
  -H "Content-Type: application/json" \
  -d '{"userName":"Test User","userHandle":"testuser","userEmail":"test@example.com","userPassword":"Test@12345","gender":"MALE","accountType":"PUBLIC"}'
```

## 📈 Monitoring & Maintenance

### Logs
- **Development**: Console output
- **Production**: Configure logback for file logging

### Database
- **Backups**: Regular MySQL backups
- **Monitoring**: Connection pool usage

### Email Service
- **Monitor**: Gmail SMTP success rates
- **Fallback**: Consider email service alternatives

## 🚀 Ready for Production!

Your Instagram Backend Application is now:
- ✅ **Secure**: No hardcoded credentials
- ✅ **Professional**: Complete documentation
- ✅ **Deployable**: Multiple deployment options
- ✅ **Maintainable**: Clean code structure
- ✅ **Scalable**: Production-ready configuration

Deploy with confidence! 🎉
