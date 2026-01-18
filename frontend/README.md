# Chit Fund Management - Frontend

Angular 19 Frontend Application for Chit Fund Management

## Quick Start

### Prerequisites
- Node.js 18+
- npm or yarn

### Setup

1. **Install Dependencies**
   ```bash
   npm install
   ```

2. **Start Development Server**
   ```bash
   npm start
   ```

Application runs on: `http://localhost:4200`

## Project Structure

```
src/
├── app/
│   ├── guards/          # Route guards
│   ├── interceptors/    # HTTP interceptors
│   ├── models/          # TypeScript interfaces
│   ├── pages/           # Page components
│   ├── services/        # API services
│   ├── app.component.*  # Root component
│   └── app.routes.ts    # Route configuration
├── styles.scss          # Global styles
├── main.ts             # Entry point
└── index.html          # HTML template
```

## Pages

### Login
- Path: `/login`
- Features: Email/password authentication, validation, error handling
- File: `pages/login/`

### Register
- Path: `/register`
- Features: User registration, role selection, password confirmation
- File: `pages/register/`

### Dashboard
- Path: `/dashboard` (Protected)
- Features: Statistics, recent chit funds, quick actions
- File: `pages/dashboard/`

### Chit Fund Management
- Path: `/chit-funds` (Protected)
- Features: List, create, edit, delete chit funds
- Files: `pages/chit-fund-list/`, `pages/chit-fund-form/`, `pages/chit-fund-detail/`

### Participant Management
- Path: `/participants` (Protected)
- Features: Manage participants in chit funds
- File: `pages/participant-list/`

### Payment Tracking
- Path: `/payments` (Protected)
- Features: Record and track payments
- File: `pages/payment-tracking/`

### Reports & Analytics
- Path: `/reports` (Protected)
- Features: View reports and analytics
- File: `pages/reports-analytics/`

## Services

### AuthService (`services/auth.service.ts`)
- User authentication
- Token management
- User state management

### ChitFundService (`services/chitfund.service.ts`)
- Chit fund operations
- CRUD operations

### ParticipantService (`services/participant.service.ts`)
- Participant management
- Add/remove participants

### PaymentService (`services/payment.service.ts`)
- Payment tracking
- Payment status updates

### UserService (`services/user.service.ts`)
- User profile management
- User listing

## Guards & Interceptors

### AuthGuard
- Protects routes that require authentication
- Checks user roles
- Redirects to login if not authenticated

### JwtInterceptor
- Automatically adds JWT token to requests
- Handles token from localStorage

## Styling

- **Tailwind CSS**: Utility-first CSS framework
- **SCSS**: For custom component styles
- **Responsive**: Mobile-first design

## Configuration

### API Endpoint
Default: `http://localhost:8080/api`

Update in services:
```typescript
private apiUrl = 'http://localhost:8080/api/chit-funds';
```

### Environment Files
- Development: Use environment-specific config
- Production: Update API endpoint before build

## Authentication Flow

1. User registers/logs in
2. Backend returns JWT tokens
3. Tokens stored in localStorage
4. JwtInterceptor adds token to requests
5. Routes protected by AuthGuard
6. Logout clears tokens and navigates to login

## Models (TypeScript Interfaces)

- `User` - User data
- `AuthRequest` - Login data
- `AuthResponse` - Login response
- `ChitFund` - Chit fund data
- `Participant` - Participant data
- `Payment` - Payment data

Located in: `models/`

## Available Commands

```bash
# Development server
npm start

# Build for production
npm run build

# Watch mode (continuous build)
npm run watch

# Run unit tests
npm test

# Run linting
npm run lint
```

## Development Server

```bash
ng serve
# or
npm start
```

Navigate to `http://localhost:4200/`

The application will automatically reload when you modify files.

## Build for Production

```bash
ng build --configuration production
# or
npm run build
```

Output: `dist/chitfund-management-frontend/`

## Features

- ✅ Responsive design (Mobile, Tablet, Desktop)
- ✅ User authentication with JWT
- ✅ Role-based access control
- ✅ Form validation
- ✅ Error handling
- ✅ Loading states
- ✅ Token management
- ✅ Automatic API token injection

## Component Architecture

- **Standalone Components**: Each component is standalone (Angular 14+)
- **Reactive Forms**: Form-based with validation
- **Observable Pattern**: RxJS for async operations
- **Lazy Loading**: Routes lazy load components

## Routing

```typescript
- /login (public)
- /register (public)
- /dashboard (protected, all authenticated users)
- /chit-funds (protected, all authenticated users)
- /chit-funds/create (protected, admin only)
- /chit-funds/:id (protected)
- /chit-funds/:id/edit (protected, admin only)
- /participants (protected)
- /payments (protected)
- /reports (protected)
```

## Error Handling

- HTTP error interceptor
- User-friendly error messages
- Form validation errors
- API error responses

## State Management

- Local component state
- BehaviorSubject for shared state (AuthService)
- localStorage for persistence

## Best Practices

- ✅ Standalone components
- ✅ Typed Angular
- ✅ Reactive programming
- ✅ Route guards
- ✅ HTTP interceptors
- ✅ Service injection
- ✅ Template binding
- ✅ Change detection optimization

## Browser Support

- Chrome (latest)
- Firefox (latest)
- Safari (latest)
- Edge (latest)

## Performance

- ✅ Tree shaking
- ✅ Lazy loading
- ✅ Bundle optimization
- ✅ Change detection
- ✅ OnPush strategy

## Testing

```bash
# Unit tests
npm test

# End-to-end tests
ng e2e
```

## Linting

```bash
ng lint
```

## Troubleshooting

**Cannot connect to backend**
- Verify backend is running on port 8080
- Check API endpoint in services
- Check CORS configuration

**Token expired error**
- Refresh token is not implemented yet
- Login again to get new token

**Routes not working**
- Verify AuthGuard is protecting routes
- Check routing configuration

**Styles not applied**
- Ensure Tailwind CSS is installed
- Check SCSS files are imported
- Build project: `npm run build`

## Environment Setup

### Development
```bash
npm install
npm start
```

### Production
```bash
npm install
npm run build
# Serve dist folder
```

## Dependencies

### Core
- @angular/common
- @angular/core
- @angular/forms
- @angular/router
- @angular/platform-browser

### Styling
- tailwindcss
- autoprefixer
- postcss

### Utilities
- rxjs
- tslib

## Documentation

For detailed API documentation, see the main [README.md](../README.md)

## Contact

For issues or questions, refer to the main README.
