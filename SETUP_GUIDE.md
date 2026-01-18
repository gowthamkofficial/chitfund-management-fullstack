# Complete Setup Guide - Chit Fund Management Application

## 📋 Overview

This is a complete full-stack application with:
- **Backend**: Spring Boot 3.2 REST API with JWT Authentication
- **Frontend**: Angular 19 with Tailwind CSS
- **Database**: MySQL 8.0
- **Authentication**: JWT Token-based with Role-Based Access Control

## 🎯 Prerequisites

### For Backend
- ✅ Java Development Kit (JDK) 17 or higher
- ✅ Apache Maven 3.8 or higher
- ✅ MySQL Server 8.0 or higher
- ✅ Git (optional)

### For Frontend
- ✅ Node.js 18 or higher
- ✅ npm 9 or higher (comes with Node.js)
- ✅ Git (optional)

### System Requirements
- ✅ At least 4GB RAM
- ✅ 500MB disk space
- ✅ Windows, macOS, or Linux

## 📂 Project Structure

```
chitfund-management-fullstack/
│
├── backend/                          # Spring Boot Application
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/chitfund/
│   │   │   │   ├── config/          # Configuration classes
│   │   │   │   ├── controller/      # REST endpoints
│   │   │   │   ├── dto/             # Data Transfer Objects
│   │   │   │   ├── entity/          # JPA Entities
│   │   │   │   ├── repository/      # Data access layer
│   │   │   │   ├── security/        # JWT & Security
│   │   │   │   ├── service/         # Business logic
│   │   │   │   └── ChitFundManagementApplication.java
│   │   │   └── resources/
│   │   │       └── application.yml
│   │   └── test/
│   ├── pom.xml                      # Maven dependencies
│   └── README.md
│
├── frontend/                        # Angular Application
│   ├── src/
│   │   ├── app/
│   │   │   ├── guards/             # Route guards
│   │   │   ├── interceptors/       # HTTP interceptors
│   │   │   ├── models/             # TypeScript interfaces
│   │   │   ├── pages/              # Page components
│   │   │   ├── services/           # API services
│   │   │   ├── app.component.*     # Root component
│   │   │   └── app.routes.ts       # Routes config
│   │   ├── assets/
│   │   ├── index.html
│   │   ├── main.ts
│   │   └── styles.scss
│   ├── package.json
│   ├── angular.json
│   ├── tsconfig.json
│   ├── tailwind.config.js
│   ├── postcss.config.js
│   └── README.md
│
├── README.md                        # Main documentation
└── .gitignore
```

## 🔧 Backend Setup (Spring Boot)

### Step 1: Install Prerequisites

**Windows**
```bash
# Check Java version
java -version
# Should show Java 17+

# Check Maven version
mvn -v
# Should show Maven 3.8+

# MySQL - Download and install from https://dev.mysql.com/downloads/mysql/
```

**macOS**
```bash
# Using Homebrew
brew install openjdk@17
brew install maven
brew install mysql

# Verify installation
java -version
mvn -v
```

**Linux (Ubuntu/Debian)**
```bash
sudo apt-get install openjdk-17-jdk
sudo apt-get install maven
sudo apt-get install mysql-server

# Verify installation
java -version
mvn -v
```

### Step 2: Create Database

Open MySQL and run:

```sql
-- Create database
CREATE DATABASE chitfund_db;

-- Create user (optional, for security)
CREATE USER 'chitfund_user'@'localhost' IDENTIFIED BY 'secure_password';
GRANT ALL PRIVILEGES ON chitfund_db.* TO 'chitfund_user'@'localhost';
FLUSH PRIVILEGES;
```

### Step 3: Configure Application

Edit `backend/src/main/resources/application.yml`:

```yaml
spring:
  application:
    name: chitfund-management
  datasource:
    url: jdbc:mysql://localhost:3306/chitfund_db
    username: root                    # or chitfund_user
    password: root                    # your password
    driver-class-name: com.mysql.cj.jdbc.Driver
  jpa:
    hibernate:
      ddl-auto: update               # Auto-create tables
    show-sql: false
    properties:
      hibernate:
        dialect: org.hibernate.dialect.MySQL8Dialect
        format_sql: true

server:
  port: 8080
  servlet:
    context-path: /api

jwt:
  secret: your-secret-key-min-256-bits-long-for-production-use-very-long-secret-key
  expiration: 86400000               # 24 hours
  refresh-expiration: 604800000      # 7 days

logging:
  level:
    root: INFO
    com.chitfund: DEBUG
```

### Step 4: Build and Run

```bash
# Navigate to backend directory
cd backend

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run

# OR run the JAR directly after building
mvn clean package
java -jar target/chitfund-management-1.0.0.jar
```

**Expected Output:**
```
Started ChitFundManagementApplication in X.XXX seconds
✅ Default admin user created successfully!
📧 Email: admin@chitfund.com
🔑 Password: Admin@123
```

### Step 5: Verify Backend

Open your browser:
- **API**: http://localhost:8080/api
- **Swagger UI**: http://localhost:8080/api/swagger-ui.html
- **API Docs**: http://localhost:8080/api/v3/api-docs

## 👑 Creating Admin Users

### Option 1: Auto-Created Admin (Recommended)

The application automatically creates a default admin user on first startup:

```
Email: admin@chitfund.com
Password: Admin@123
```

Just log in with these credentials!

### Option 2: Register as Admin via UI

1. Go to http://localhost:4200/register
2. Fill the registration form:
   - **Name**: Your Admin Name
   - **Email**: your-email@domain.com
   - **Password**: Your Secure Password
   - **Role**: Select **ADMIN**
   - **Confirm Password**: Repeat your password
3. Click **Sign Up**
4. You'll be redirected to login page
5. Log in with your email and password

✅ You now have admin access!

### Option 3: Create Admin via SQL (Direct Database)

If you need to create an admin directly in the database:

**Connect to MySQL:**
```bash
mysql -u root -p
# Enter password: 123456
use chitfund_db;
```

**Create admin user:**
```sql
INSERT INTO users (name, email, password, role, is_active, created_at, updated_at) 
VALUES (
  'Admin User',
  'admin@chitfund.com',
  '$2a$10$slYQmyNdGzin7olVG2p1dOJHJL8qB8W9VPcUyS3.P1vJ5k5Z9Z9ya',
  'ADMIN',
  true,
  NOW(),
  NOW()
);
```

Then log in with:
- **Email**: admin@chitfund.com
- **Password**: Admin@123

### Admin Capabilities

Once logged in as admin, you can:
- ✅ Create and manage chit funds
- ✅ Add/remove participants
- ✅ Record and update payments
- ✅ View all users and reports
- ✅ Mark payments as completed or overdue
- ✅ Cancel chit funds if needed

### Security Notes

⚠️ **Important:**
1. Change the default admin password immediately after first login
2. Use strong passwords (min 8 chars with mixed case, numbers, symbols)
3. Keep JWT secret key safe in production
4. Never commit credentials to version control

## 🚀 Frontend Setup (Angular)

### Step 1: Install Node.js

Download from https://nodejs.org/ (LTS version 18+)

Verify installation:
```bash
node --version
npm --version
```

### Step 2: Install Dependencies

```bash
# Navigate to frontend directory
cd frontend

# Install all dependencies
npm install
```

This will install:
- Angular 19 CLI
- Tailwind CSS
- RxJS
- TypeScript
- And other dependencies

### Step 3: Configure API Endpoint

The default API endpoint is already set to `http://localhost:8080/api`

If you need to change it, edit the service files in `src/app/services/`:

```typescript
private apiUrl = 'http://localhost:8080/api';
```

### Step 4: Start Development Server

```bash
# Start Angular development server
npm start
# OR
ng serve
```

**Expected Output:**
```
✔ Compiled successfully.

Application bundle generated successfully.
The 'build' process is still running in the background.

Initial Chunk Files   | Names         | Size
vendor.js             | vendor        | 3.50 MB
styles.css            | styles        | 150 kB
main.js               | main          | 250 kB
```

### Step 5: Access the Application

Open your browser:
- **Application**: http://localhost:4200
- **Hot Reload**: Enabled (changes auto-reload)

## 🔐 Testing the Application

### Create Test Accounts

**Admin Account**
1. Go to http://localhost:4200/register
2. Fill form:
   - Name: Admin User
   - Email: admin@example.com
   - Password: password123
   - Role: Administrator
3. Click Sign Up

**Participant Account**
1. Register with:
   - Name: John Doe
   - Email: participant@example.com
   - Password: password123
   - Role: Participant

### Test Features

**Login**
- Navigate to http://localhost:4200/login
- Use credentials from registration
- Verify you're redirected to dashboard

**Dashboard**
- View statistics
- See recent chit funds
- Check overview

**Admin Features (Login as Admin)**
- Create new chit fund (go to Chit Funds → Create New)
- Add participants
- Record payments
- View all users

**Participant Features**
- View dashboard
- See joined chit funds
- View payment history

## 🛠️ Build for Production

### Backend

```bash
cd backend
mvn clean package -DskipTests
# JAR file: target/chitfund-management-1.0.0.jar
```

### Frontend

```bash
cd frontend
npm run build
# Output: dist/chitfund-management-frontend/
```

## 📊 Database Tables

Tables created automatically on startup:

1. **users** - User information
2. **chit_funds** - Chit fund details
3. **participants** - Participant records
4. **payments** - Payment transactions

## 🔑 Default Test Credentials

After registration:
```
Email: admin@example.com
Password: password123
Role: Administrator
```

## 🐛 Troubleshooting

### Backend Issues

**Error: Failed to configure a DataSource**
```
Solution: Ensure MySQL is running and credentials are correct
```

**Error: Port 8080 already in use**
```
Solution: Change port in application.yml or kill process using port 8080
```

**Error: Maven not found**
```
Solution: Add Maven to PATH environment variable
```

### Frontend Issues

**Error: Cannot find module**
```bash
Solution: 
cd frontend
rm -rf node_modules
npm install
```

**Error: ng command not found**
```bash
Solution: 
npm install -g @angular/cli
```

**Error: Cannot connect to API**
```
Solution: 
1. Ensure backend is running (port 8080)
2. Check API endpoint in services/
3. Check CORS configuration
```

## 📝 Important Notes

### Security
- Change JWT secret in production
- Use HTTPS in production
- Store sensitive data securely
- Implement refresh token rotation

### Database
- Regular backups recommended
- Use strong MySQL passwords
- Enable SSL for connections

### Frontend
- Build before deployment
- Configure correct API endpoint
- Test on multiple browsers

### API Documentation
- Full Swagger documentation available
- Test endpoints in Swagger UI
- All endpoints documented with examples

## 📚 API Endpoints Summary

### Authentication
- `POST /auth/register` - Register new user
- `POST /auth/login` - Login user

### Chit Funds
- `POST /chit-funds` - Create (Admin)
- `GET /chit-funds` - List all
- `GET /chit-funds/{id}` - Details
- `PUT /chit-funds/{id}` - Update (Admin)
- `DELETE /chit-funds/{id}` - Delete (Admin)

### Participants
- `POST /chit-funds/{id}/participants` - Add (Admin)
- `GET /chit-funds/{id}/participants` - List
- `DELETE /chit-funds/{id}/participants/{pId}` - Remove (Admin)

### Payments
- `POST /chit-funds/{id}/payments` - Record (Admin)
- `GET /chit-funds/{id}/payments` - List
- `PUT /chit-funds/{id}/payments/{pId}/status/{status}` - Update (Admin)

## 🚢 Deployment Guide

### Heroku Deployment (Backend)
```bash
# Create Heroku app
heroku create chitfund-api

# Set environment variables
heroku config:set JWT_SECRET=your-secret
heroku config:set DB_URL=mysql://...

# Deploy
git push heroku main
```

### Netlify/Vercel Deployment (Frontend)
```bash
# Build
npm run build

# Deploy dist folder to Netlify or Vercel
```

## 💡 Tips

- **Hot Reload**: Changes in code automatically reload (both frontend & backend)
- **API Testing**: Use Swagger UI for testing endpoints
- **Debugging**: Check browser console (F12) and server logs
- **Version Control**: Use `.gitignore` provided
- **Performance**: Frontend builds are optimized automatically

## 📞 Support

If you encounter issues:

1. Check the README files in each directory
2. Review error messages carefully
3. Check logs in console/terminal
4. Verify all prerequisites are installed
5. Ensure ports 8080 (backend) and 4200 (frontend) are available

## ✅ Verification Checklist

Before considering setup complete:

- [ ] Java 17+ installed and working
- [ ] Maven installed and working
- [ ] MySQL installed and running
- [ ] Node.js 18+ installed
- [ ] npm installed and working
- [ ] Database `chitfund_db` created
- [ ] Backend builds successfully
- [ ] Backend runs without errors
- [ ] Swagger UI accessible
- [ ] Frontend dependencies installed
- [ ] Frontend runs on localhost:4200
- [ ] Can register new user
- [ ] Can login successfully
- [ ] Dashboard displays correctly
- [ ] Can create chit fund (admin)
- [ ] Can view chit funds

## 🎉 Next Steps

1. ✅ Complete the setup
2. 📖 Read the main README.md
3. 🏗️ Explore the codebase
4. 🔧 Customize for your needs
5. 📱 Add more features
6. 🚀 Deploy to production

---

**Enjoy building with Chit Fund Management Application!** 🎊
