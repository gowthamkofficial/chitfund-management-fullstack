# Chit Fund Management Application

A complete full-stack application for managing chit funds with user authentication, participant management, and payment tracking.

## Project Structure

```
chitfund-management-fullstack/
├── backend/          # Spring Boot REST API
└── frontend/         # Angular 19 Frontend
```

## Features

### Backend (Spring Boot)
- ✅ User Authentication & Registration with JWT
- ✅ Role-based Access Control (Admin/Participant)
- ✅ Chit Fund Management (Create, Read, Update, Delete)
- ✅ Participant Management
- ✅ Payment Tracking & History
- ✅ Swagger API Documentation
- ✅ CORS Configuration for Frontend Communication
- ✅ Input Validation & Error Handling
- ✅ Comprehensive Logging

### Frontend (Angular 19)
- ✅ Responsive UI with Tailwind CSS & SCSS
- ✅ User Authentication (Login/Register)
- ✅ Dashboard with Statistics
- ✅ Chit Fund Management Pages
- ✅ Participant Management
- ✅ Payment Tracking Interface
- ✅ Reports & Analytics
- ✅ Route Guards & Authorization
- ✅ JWT Token Management

## Prerequisites

### Backend
- Java 17+
- Maven 3.8+
- MySQL 8.0+

### Frontend
- Node.js 18+
- npm or yarn

## Setup Instructions

### Backend Setup

1. **Clone/Navigate to Backend Directory**
   ```bash
   cd backend
   ```

2. **Configure Database**
   - Create MySQL database:
   ```sql
   CREATE DATABASE chitfund_db;
   ```

   - Update `src/main/resources/application.yml`:
   ```yaml
   datasource:
     url: jdbc:mysql://localhost:3306/chitfund_db
     username: root
     password: your_password
   ```

3. **Build the Application**
   ```bash
   mvn clean install
   ```

4. **Run the Application**
   ```bash
   mvn spring-boot:run
   ```

The backend will start on `http://localhost:8080/api`

5. **Access Swagger API Documentation**
   ```
   http://localhost:8080/api/swagger-ui.html
   ```

### Frontend Setup

1. **Navigate to Frontend Directory**
   ```bash
   cd frontend
   ```

2. **Install Dependencies**
   ```bash
   npm install
   ```

3. **Update API Configuration (if needed)**
   - Check services in `src/app/services/` for API URLs
   - Default: `http://localhost:8080/api`

4. **Start Development Server**
   ```bash
   npm start
   ```

The frontend will be available at `http://localhost:4200`

5. **Build for Production**
   ```bash
   npm run build
   ```

## API Endpoints

### Authentication
- `POST /auth/register` - Register new user
- `POST /auth/login` - Login user

### Users
- `GET /users/{id}` - Get user details
- `PUT /users/{id}` - Update user
- `GET /users` - Get all users (Admin only)
- `GET /users/role/{role}` - Get users by role (Admin only)

### Chit Funds
- `POST /chit-funds` - Create chit fund (Admin only)
- `GET /chit-funds` - Get all chit funds
- `GET /chit-funds/{id}` - Get chit fund details
- `PUT /chit-funds/{id}` - Update chit fund (Admin only)
- `DELETE /chit-funds/{id}` - Delete chit fund (Admin only)
- `GET /chit-funds/user/{userId}` - Get user's chit funds

### Participants
- `POST /chit-funds/{chitFundId}/participants` - Add participant (Admin only)
- `GET /chit-funds/{chitFundId}/participants` - Get participants
- `DELETE /chit-funds/{chitFundId}/participants/{participantId}` - Remove participant (Admin only)

### Payments
- `POST /chit-funds/{chitFundId}/payments` - Record payment (Admin only)
- `GET /chit-funds/{chitFundId}/payments` - Get payment history
- `PUT /chit-funds/{chitFundId}/payments/{paymentId}/status/{status}` - Update payment status (Admin only)
- `GET /chit-funds/{chitFundId}/payments/overdue` - Get overdue payments (Admin only)

## Database Schema

### Users Table
```sql
- id (Primary Key)
- name
- email (Unique)
- password
- role (ADMIN/PARTICIPANT)
- is_active
- created_at
- updated_at
```

### Chit Funds Table
```sql
- id (Primary Key)
- name
- amount
- duration (in months)
- start_date
- end_date
- status (ACTIVE/COMPLETED/CANCELLED)
- number_of_participants
- created_by (Foreign Key to User)
- created_at
- updated_at
```

### Participants Table
```sql
- id (Primary Key)
- user_id (Foreign Key to User)
- chit_fund_id (Foreign Key to ChitFund)
- status (ACTIVE/INACTIVE/REMOVED)
- joined_at
- created_at
- updated_at
```

### Payments Table
```sql
- id (Primary Key)
- participant_id (Foreign Key to Participant)
- chit_fund_id (Foreign Key to ChitFund)
- amount
- payment_date
- due_date
- status (PENDING/COMPLETED/OVERDUE/FAILED)
- remarks
- created_at
- updated_at
```

## Key Technologies

### Backend
- Spring Boot 3.2.0
- Spring Security with JWT
- Spring Data JPA & Hibernate
- MySQL 8.0
- Springdoc OpenAPI (Swagger)
- Lombok
- Maven

### Frontend
- Angular 19
- RxJS 7.8
- Tailwind CSS 3.4
- Reactive Forms
- Angular Router
- HTTP Client

## Project Pages

### Login Page
- Email and password authentication
- Form validation
- Error handling
- Link to registration

### Register Page
- User registration with role selection
- Password confirmation validation
- Email validation
- Role selection (Admin/Participant)

### Dashboard
- Overview statistics (Total chit funds, active funds, overdue payments)
- Recent chit funds list
- Quick action buttons
- Charts and analytics placeholder

### Chit Fund Management
- List all chit funds with filtering
- Create new chit funds (Admin only)
- View chit fund details
- Edit chit fund information (Admin only)
- Delete chit funds (Admin only)

### Participant Management
- View participants in chit funds
- Add new participants (Admin only)
- Remove participants (Admin only)
- View participant status

### Payment Tracking
- Record payments
- View payment history
- Track overdue payments
- Update payment status (Admin only)

### Reports & Analytics
- View comprehensive reports
- Payment analytics
- Chit fund performance metrics
- Download reports

## Authentication & Authorization

### JWT Token
- Access Token: 24-hour expiration
- Refresh Token: 7-day expiration
- Token stored in localStorage
- Automatic token injection in API requests

### Role-Based Access
- **Admin**: Full access to all features
- **Participant**: Limited access (view own funds, make payments)

## Error Handling

The application includes comprehensive error handling:
- API validation errors
- JWT token validation
- Database transaction errors
- Network error handling
- User-friendly error messages

## Security Features

- ✅ Password encryption (BCrypt)
- ✅ JWT-based authentication
- ✅ CORS configuration
- ✅ SQL injection prevention (JPA)
- ✅ CSRF protection
- ✅ Input validation
- ✅ Rate limiting ready

## Running Tests

### Backend
```bash
cd backend
mvn test
```

### Frontend
```bash
cd frontend
npm test
```

## Deployment

### Backend Deployment
1. Build JAR: `mvn clean package`
2. Deploy to server (Tomcat, Cloud, etc.)
3. Configure environment variables
4. Setup database

### Frontend Deployment
1. Build: `npm run build`
2. Serve static files from `dist/` folder
3. Configure API endpoint for production

## Troubleshooting

### Backend Issues
- Ensure MySQL is running
- Check database credentials in application.yml
- Verify Java version (17+)
- Check port 8080 is available

### Frontend Issues
- Ensure Node.js is installed (18+)
- Clear node_modules and reinstall: `rm -rf node_modules && npm install`
- Check API endpoint configuration
- Ensure backend is running before starting frontend

## Development Notes

- **Hot Reload**: Both backend and frontend support hot reload
- **CORS**: Configured for localhost:4200
- **API Documentation**: Available at `/api/swagger-ui.html`
- **Database**: Auto-creates tables on first run (H2 or configured MySQL)

## Future Enhancements

- [ ] Email notifications for payments
- [ ] SMS alerts for overdue payments
- [ ] Payment reminders
- [ ] Advanced reporting and exports
- [ ] Mobile app
- [ ] Real-time notifications with WebSocket
- [ ] Payment gateway integration
- [ ] Audit logging
- [ ] Two-factor authentication
- [ ] Investment returns calculation

## Support

For issues or questions, please create an issue in the repository.

## License

This project is open source and available under the MIT License.
