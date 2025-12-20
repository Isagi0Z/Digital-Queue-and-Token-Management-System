# Digital Queue Management System

A comprehensive digital queue and token management system built with Spring Boot backend and HTML/CSS/JavaScript frontend. This system allows organizations to efficiently manage service queues, generate tokens, and track customer wait times with AI-predicted estimates.

## 🎯 Features

### Core Functionality
- **User Management** - Register and manage system users with different roles (ADMIN, OPERATOR, USER)
- **Queue Management** - Create, update, and manage service queues
- **Token Generation** - Generate queue tokens with automatic numbering
- **Wait Time Prediction** - AI-inspired algorithm to estimate waiting times
- **Token Status Tracking** - Track tokens through WAITING, SERVED, and SKIPPED states
- **Real-time Updates** - View queue status and token information in real-time

### Technical Features
- RESTful API architecture
- PostgreSQL database for data persistence
- JPA/Hibernate for ORM
- CORS configuration for frontend integration
- Input validation
- Exception handling

## 📋 Prerequisites

Before you begin, ensure you have the following installed:

- **Java 17** or higher
- **Maven 3.6+**
- **PostgreSQL 12+**
- **Node.js** (optional, for frontend development)
- **Git** (for cloning the repository)

## 🛠️ Installation & Setup

### 1. Clone the Repository

```bash
git clone <repository-url>
cd digital-queue-system
```

### 2. Database Setup

1. **Install PostgreSQL** if not already installed
2. **Create a database**:
   ```sql
   CREATE DATABASE digitalqueue;
   ```

3. **Update Database Configuration**
   
   Edit `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/digitalqueue
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

### 3. Backend Setup

1. **Build the project**:
   ```bash
   mvn clean install
   ```

2. **Run the application**:
   ```bash
   mvn spring-boot:run
   ```

   Or use the Maven wrapper:
   ```bash
   ./mvnw spring-boot:run
   ```

   On Windows:
   ```bash
   mvnw.cmd spring-boot:run
   ```

3. **Verify the backend is running**:
   - The application will start on `http://localhost:8080`
   - Check the console for: `✅ Spring Boot connected to PostgreSQL successfully!`

### 4. Frontend Setup

The frontend consists of static HTML files that can be opened directly in a browser or served through a web server.

**Option 1: Direct Browser Access**
- Navigate to the `frontend` folder
- Open `index.html` in your web browser
- Note: Some features may require a local web server due to CORS restrictions

**Option 2: Using a Local Web Server** (Recommended)

Using Python:
```bash
cd frontend
python -m http.server 8000
```

Using Node.js (http-server):
```bash
npm install -g http-server
cd frontend
http-server -p 8000
```

Then access the application at `http://localhost:8000`

## 📱 Usage Guide

### 1. User Registration

Before using the system, you need to register users:

**API Endpoint:**
```http
POST /api/users/register
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john@example.com",
  "role": "ADMIN"
}
```

**Available Roles:**
- `ADMIN` - Full system access
- `OPERATOR` - Can manage queues and tokens
- `USER` - Basic user access

### 2. User Login

**API Endpoint:**
```http
POST /api/auth/login
Content-Type: application/json

{
  "email": "john@example.com",
  "role": "ADMIN"
}
```

### 3. Queue Management

**Create a Queue:**
```http
POST /api/queues/add
Content-Type: application/json

{
  "name": "Customer Service",
  "location": "Floor 2, Room 201",
  "status": "ACTIVE"
}
```

**Get All Queues:**
```http
GET /api/queues
```

**Get Queue by Name:**
```http
GET /api/queues/{name}
```

**Delete Queue:**
```http
DELETE /api/queues/{id}
```

### 4. Token Management

**Generate a Token:**
```http
POST /api/tokens/generate?queueId=1&tokenNumber=1
```

**Get Tokens for a Queue:**
```http
GET /api/queues/{id}/tokens
```

**Mark Token as Served:**
```http
PUT /api/tokens/{tokenId}/serve
```

## 🔌 API Endpoints

### Authentication
- `POST /api/auth/login` - User login with email and role

### Users
- `GET /api/users` - Get all registered users
- `GET /api/users/{email}` - Get user by email address
- `POST /api/users/register` - Register a new user

### Queues
- `GET /api/queues` - Get all queues
- `GET /api/queues/{name}` - Get queue by name
- `GET /api/queues/{id}/tokens` - Get all tokens for a specific queue
- `POST /api/queues/add` - Create a new queue
- `DELETE /api/queues/{id}` - Delete a queue by ID

### Tokens
- `POST /api/tokens/generate` - Generate a new token for a queue
- `PUT /api/tokens/{tokenId}/serve` - Mark a token as served

## 🏗️ Project Structure

```
digital-queue-system/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/digitalqueue/
│   │   │       ├── config/          # Configuration classes (CORS)
│   │   │       ├── controller/      # REST controllers
│   │   │       ├── model/           # Entity models (User, Queue, Token)
│   │   │       ├── repository/      # JPA repositories
│   │   │       ├── service/         # Business logic services
│   │   │       └── exception/      # Custom exceptions
│   │   └── resources/
│   │       └── application.properties  # Application configuration
│   └── test/                        # Test files
├── frontend/
│   ├── index.html                   # Main landing page
│   ├── login.html                   # Login page
│   ├── dashboard.html               # Dashboard view
│   ├── user.html                    # User management
│   └── view.html                    # Queue/token view
├── pom.xml                          # Maven dependencies
├── mvnw                             # Maven wrapper (Unix)
└── mvnw.cmd                         # Maven wrapper (Windows)
```

## 🗄️ Database Schema

### Users Table
- `id` (Long, Primary Key)
- `name` (String, Not Null)
- `email` (String, Unique, Not Null)
- `role` (String, Not Null)

### Queues Table
- `id` (Long, Primary Key)
- `name` (String, Not Null)
- `location` (String)
- `status` (String, Not Null) - ACTIVE/INACTIVE

### Tokens Table
- `id` (Long, Primary Key)
- `token_number` (Integer, Not Null)
- `status` (String, Not Null) - WAITING/SERVED/SKIPPED
- `estimated_wait_time` (Integer) - in minutes
- `queue_id` (Long, Foreign Key)
- `user_id` (Long, Foreign Key, Nullable)

## 🎨 Technologies Used

### Backend
- **Spring Boot 3.5.6** - Java framework
- **Spring Data JPA** - Data persistence
- **PostgreSQL** - Relational database
- **Hibernate** - ORM framework
- **Maven** - Dependency management
- **Jakarta Validation** - Input validation

### Frontend
- **HTML5** - Markup
- **CSS3** - Styling
- **JavaScript** - Client-side logic
- **Bootstrap** - UI framework (if used)

## 🔧 Configuration

### Application Properties

Key configuration in `src/main/resources/application.properties`:

```properties
# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/digitalqueue
spring.datasource.username=postgres
spring.datasource.password=your_password

# JPA Settings
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# Server
server.port=8080
```

### CORS Configuration

CORS is configured in `CorsConfig.java` to allow frontend access from any origin. For production, restrict this to specific domains.

## 🚀 Running the Application

### Development Mode

1. **Start PostgreSQL** service
2. **Run the Spring Boot application**:
   ```bash
   mvn spring-boot:run
   ```
3. **Open the frontend** in a browser or serve it through a web server

### Production Mode

1. **Build the JAR file**:
   ```bash
   mvn clean package
   ```

2. **Run the JAR**:
   ```bash
   java -jar target/digital-queue-system-0.0.1-SNAPSHOT.jar
   ```

## 🧪 Testing

Run tests (currently skipped):
```bash
mvn test
```

To enable tests, remove or modify the `skipTests` configuration in `pom.xml`.

## 📝 API Request Examples

### Register User
```bash
curl -X POST http://localhost:8080/api/users/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "role": "ADMIN"
  }'
```

### Create Queue
```bash
curl -X POST http://localhost:8080/api/queues/add \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Customer Service",
    "location": "Floor 2",
    "status": "ACTIVE"
  }'
```

### Generate Token
```bash
curl -X POST "http://localhost:8080/api/tokens/generate?queueId=1&tokenNumber=1"
```

## 🐛 Troubleshooting

### Common Issues

1. **Database Connection Error**
   - Verify PostgreSQL is running
   - Check database credentials in `application.properties`
   - Ensure database `digitalqueue` exists

2. **Port Already in Use**
   - Change `server.port` in `application.properties`
   - Or stop the process using port 8080

3. **CORS Errors**
   - Ensure CORS configuration is correct
   - Use a web server for frontend instead of opening HTML directly

4. **Build Failures**
   - Ensure Java 17+ is installed
   - Run `mvn clean install` to rebuild
   - Check Maven dependencies are downloaded

## 📄 License

This project is open source and available for educational and commercial use.

## 👥 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

## 📧 Support

For issues, questions, or contributions, please open an issue in the repository.

---

**Built with ❤️ using Spring Boot and PostgreSQL**

