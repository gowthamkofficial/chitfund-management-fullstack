# Quick Reference Guide

## ⚡ Quick Start Commands

### Backend
```bash
cd backend
mvn spring-boot:run
# Runs on: http://localhost:8080/api
```

### Frontend
```bash
cd frontend
npm install    # Only once
npm start
# Runs on: http://localhost:4200
```

## 🔐 Authentication Flow

```
User Registration/Login
         ↓
Backend validates credentials
         ↓
Generates JWT Access & Refresh Tokens
         ↓
Frontend stores tokens in localStorage
         ↓
JwtInterceptor adds token to all requests
         ↓
Backend validates token
         ↓
User gains access
```

## 📋 Default Ports

| Service | URL | Purpose |
|---------|-----|---------|
| Backend API | http://localhost:8080/api | REST API |
| Swagger UI | http://localhost:8080/api/swagger-ui.html | API Documentation |
| Frontend | http://localhost:4200 | Angular App |
| MySQL | localhost:3306 | Database |

## � Default Admin Account

**Auto-created on first backend startup:**
```
Email: admin@chitfund.com
Password: Admin@123
```

Or create your own:
```bash
# Option 1: Register via UI (http://localhost:4200/register)
# Select Role: ADMIN

# Option 2: Direct SQL
mysql -u root -p
use chitfund_db;

INSERT INTO users (name, email, password, role, is_active, created_at, updated_at) 
VALUES (
  'Admin User',
  'admin@example.com',
  '$2a$10$slYQmyNdGzin7olVG2p1dOJHJL8qB8W9VPcUyS3.P1vJ5k5Z9Z9ya',
  'ADMIN',
  true,
  NOW(),
  NOW()
);
```

## �🗄️ Database Quick Reference

```sql
-- Create database
CREATE DATABASE chitfund_db;

-- Show tables
USE chitfund_db;
SHOW TABLES;

-- Check users
SELECT * FROM users;

-- Check chit funds
SELECT * FROM chit_funds;

-- Check participants
SELECT * FROM participants;

-- Check payments
SELECT * FROM payments;
```

## 👥 User Roles

| Role | Permissions |
|------|-------------|
| **ADMIN** | Create/Edit/Delete chit funds, Add/Remove participants, Record payments, View reports |
| **PARTICIPANT** | View chit funds, View dashboard, Make payments, View own payment history |

## 🛣️ Routes Overview

| Route | Access | Purpose |
|-------|--------|---------|
| `/login` | Public | User login |
| `/register` | Public | User registration |
| `/dashboard` | Authenticated | Dashboard & overview |
| `/chit-funds` | Authenticated | List chit funds |
| `/chit-funds/create` | Admin Only | Create new chit fund |
| `/chit-funds/:id` | Authenticated | Chit fund details |
| `/participants` | Authenticated | Manage participants |
| `/payments` | Authenticated | Track payments |
| `/reports` | Authenticated | View reports |

## 🔑 Key API Endpoints

### Authentication
```
POST /auth/register          # Create account
POST /auth/login            # Login
```

### Chit Funds
```
POST   /chit-funds                      # Create (Admin)
GET    /chit-funds                      # List all
GET    /chit-funds/{id}                 # Get details
PUT    /chit-funds/{id}                 # Update (Admin)
DELETE /chit-funds/{id}                 # Delete (Admin)
```

### Participants
```
POST   /chit-funds/{id}/participants           # Add (Admin)
GET    /chit-funds/{id}/participants           # List
DELETE /chit-funds/{id}/participants/{pId}     # Remove (Admin)
```

### Payments
```
POST /chit-funds/{id}/payments                                    # Record (Admin)
GET  /chit-funds/{id}/payments                                    # List
PUT  /chit-funds/{id}/payments/{pId}/status/{status}             # Update (Admin)
GET  /chit-funds/{id}/payments/overdue                           # Overdue list (Admin)
```

## 📦 Project Dependencies

### Backend
- Spring Boot 3.2.0
- Spring Data JPA
- Spring Security
- MySQL Connector
- JWT (jjwt)
- Springdoc OpenAPI (Swagger)
- Lombok

### Frontend
- Angular 19
- RxJS 7.8
- Tailwind CSS 3.4
- TypeScript 5.6

## 🎨 Tailwind CSS Classes Used

```html
<!-- Buttons -->
<button class="btn btn-primary">Primary</button>
<button class="btn btn-secondary">Secondary</button>
<button class="btn btn-danger">Danger</button>

<!-- Cards -->
<div class="card">Content</div>

<!-- Alerts -->
<div class="alert alert-success">Success message</div>
<div class="alert alert-error">Error message</div>
<div class="alert alert-info">Info message</div>

<!-- Grid -->
<div class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4">
  <!-- Items -->
</div>

<!-- Spacing -->
<div class="p-4 mb-4 px-6 py-3">Content</div>
```

## 🐛 Common Error Solutions

| Error | Solution |
|-------|----------|
| Port 8080 in use | `netstat -ano \| findstr :8080` (Windows) or `lsof -i :8080` (Mac/Linux) |
| MySQL connection failed | Check MySQL is running and credentials are correct |
| Cannot find ng command | `npm install -g @angular/cli` |
| Module not found (Frontend) | Delete node_modules and run `npm install` again |
| CORS error | Check backend CORS configuration |
| Token expired | Login again to get new token |

## 📝 File Structure Quick Navigation

```
Find Java files:        backend/src/main/java/com/chitfund/
Find Angular files:     frontend/src/app/
Find styles:           
  Backend: N/A
  Frontend: frontend/src/styles.scss
Find configs:
  Backend: backend/src/main/resources/application.yml
  Frontend: frontend/angular.json, tailwind.config.js
```

## 🔄 Common Development Tasks

### Change API Port (Backend)
Edit: `backend/src/main/resources/application.yml`
```yaml
server:
  port: 9000  # Change from 8080
```

### Change Frontend Port
```bash
ng serve --port 3000
```

### Database Reset
```sql
DROP DATABASE chitfund_db;
CREATE DATABASE chitfund_db;
```

### Clear Frontend Cache
```bash
npm run build -- --configuration development
```

### View Backend Logs
```bash
# Watch logs
tail -f backend/logs/chitfund.log
```

## 📊 Data Models Quick Reference

### User
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john@example.com",
  "role": "ADMIN",
  "isActive": true
}
```

### ChitFund
```json
{
  "id": 1,
  "name": "Monthly Chit",
  "amount": 100000,
  "duration": 12,
  "startDate": "2024-01-01",
  "endDate": "2024-12-31",
  "status": "ACTIVE",
  "numberOfParticipants": 10
}
```

### Participant
```json
{
  "id": 1,
  "userId": 2,
  "userName": "John",
  "chitFundId": 1,
  "status": "ACTIVE"
}
```

### Payment
```json
{
  "id": 1,
  "participantId": 1,
  "chitFundId": 1,
  "amount": 10000,
  "paymentDate": "2024-01-15",
  "dueDate": "2024-01-10",
  "status": "COMPLETED"
}
```

## 🚀 Performance Tips

1. **Frontend**: Use OnPush change detection
2. **Backend**: Enable query caching
3. **Database**: Add indexes on frequently queried columns
4. **API**: Implement pagination for large datasets
5. **Images**: Optimize image sizes
6. **CSS**: Purge unused Tailwind classes in production

## 🔐 Security Checklist

- [ ] Change JWT secret in production
- [ ] Use strong database passwords
- [ ] Enable HTTPS in production
- [ ] Implement rate limiting
- [ ] Use environment variables for secrets
- [ ] Validate all user inputs
- [ ] Implement CORS properly
- [ ] Use CSRF tokens
- [ ] Add request logging
- [ ] Regular security updates

## 📞 Getting Help

**For Backend issues:**
1. Check `backend/README.md`
2. Review `backend/src/main/resources/application.yml`
3. Check server logs
4. Test with Swagger UI

**For Frontend issues:**
1. Check `frontend/README.md`
2. Open browser DevTools (F12)
3. Check Network tab
4. Check Console tab

**For Database issues:**
1. Verify MySQL is running
2. Check connection string
3. Verify user permissions
4. Check firewall settings

## 📚 Documentation Files

- `README.md` - Main documentation
- `SETUP_GUIDE.md` - Detailed setup instructions
- `backend/README.md` - Backend specific guide
- `frontend/README.md` - Frontend specific guide
- `backend/src/main/resources/application.yml` - Configuration

---

**Keep this reference handy for quick development!** 🚀
