# Architecture Overview

## System Architecture Diagram

```
┌─────────────────────────────────────────────────────────────────────┐
│                        CLIENT (Web Browser)                         │
└─────────────────────────────────────────────────────────────────────┘
                                  │
                                  │ HTTP/HTTPS
                                  │
┌─────────────────────────────────────────────────────────────────────┐
│                    Angular 19 Frontend (Port 4200)                  │
├─────────────────────────────────────────────────────────────────────┤
│                                                                     │
│  ┌──────────────────────────────────────────────────────────────┐  │
│  │                      App Component                           │  │
│  │              (Root Component with Navigation)               │  │
│  └────────────────────────┬─────────────────────────────────────┘  │
│                           │                                         │
│          ┌────────────────┼────────────────┐                        │
│          │                │                │                        │
│  ┌───────▼──────┐ ┌──────▼────────┐ ┌────▼──────────┐              │
│  │Login/Register│ │ Dashboard     │ │Chit Fund Pages│              │
│  │Pages         │ │               │ │               │              │
│  └──────────────┘ └──────────────┘ └────────────────┘              │
│                                                                     │
│  ┌──────────────────────────────────────────────────────────────┐  │
│  │              Services Layer (API Communication)              │  │
│  │  ┌──────────────┐ ┌──────────────┐ ┌──────────────┐          │  │
│  │  │AuthService   │ │ChitFundService│ │PaymentService│         │  │
│  │  └──────────────┘ └──────────────┘ └──────────────┘          │  │
│  │  ┌──────────────┐ ┌──────────────┐                            │  │
│  │  │UserService   │ │ParticipantService│                        │  │
│  │  └──────────────┘ └──────────────┘                            │  │
│  └──────────────────────────────────────────────────────────────┘  │
│                                                                     │
│  ┌──────────────────────────────────────────────────────────────┐  │
│  │           HTTP Client + JwtInterceptor                       │  │
│  │     (Automatic JWT Token Injection to Requests)             │  │
│  └──────────────────────────────────────────────────────────────┘  │
│                                                                     │
│  ┌──────────────────────────────────────────────────────────────┐  │
│  │            Security & Guards                                 │  │
│  │  ┌──────────────┐ ┌──────────────┐                            │  │
│  │  │AuthGuard     │ │JwtInterceptor│                            │  │
│  │  └──────────────┘ └──────────────┘                            │  │
│  └──────────────────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────────────────┘
                                  │
                                  │ REST API Calls (JSON)
                                  │
┌─────────────────────────────────────────────────────────────────────┐
│              Spring Boot Backend (Port 8080)                        │
├─────────────────────────────────────────────────────────────────────┤
│                                                                     │
│  ┌──────────────────────────────────────────────────────────────┐  │
│  │            Controller Layer (REST Endpoints)                 │  │
│  │  ┌──────────────┐ ┌──────────────┐ ┌──────────────┐          │  │
│  │  │AuthController│ │ChitFundContr.│ │PaymentContr. │          │  │
│  │  └──────────────┘ └──────────────┘ └──────────────┘          │  │
│  │  ┌──────────────┐ ┌──────────────┐                            │  │
│  │  │UserController│ │ParticipantC. │                            │  │
│  │  └──────────────┘ └──────────────┘                            │  │
│  └──────────────────────────────────────────────────────────────┘  │
│                           │                                         │
│  ┌────────────────────────▼─────────────────────────────────────┐  │
│  │          Service Layer (Business Logic)                      │  │
│  │  ┌──────────────┐ ┌──────────────┐ ┌──────────────┐          │  │
│  │  │AuthService   │ │ChitFundServ. │ │PaymentServ.  │          │  │
│  │  └──────────────┘ └──────────────┘ └──────────────┘          │  │
│  │  ┌──────────────┐ ┌──────────────┐                            │  │
│  │  │UserService   │ │ParticipantS. │                            │  │
│  │  └──────────────┘ └──────────────┘                            │  │
│  └──────────────────────────────────────────────────────────────┘  │
│                           │                                         │
│  ┌────────────────────────▼─────────────────────────────────────┐  │
│  │        Repository Layer (Data Access)                        │  │
│  │  ┌──────────────┐ ┌──────────────┐ ┌──────────────┐          │  │
│  │  │UserRepository│ │ChitFundRepo. │ │PaymentRepo.  │          │  │
│  │  └──────────────┘ └──────────────┘ └──────────────┘          │  │
│  │  ┌──────────────┐                                             │  │
│  │  │ParticipantRep│                                             │  │
│  │  └──────────────┘                                             │  │
│  └──────────────────────────────────────────────────────────────┘  │
│                           │                                         │
│  ┌────────────────────────▼─────────────────────────────────────┐  │
│  │           Security Layer                                     │  │
│  │  ┌──────────────────────────────────────────────────────┐    │  │
│  │  │  JwtTokenProvider | JwtAuthenticationFilter          │    │  │
│  │  │  CustomUserDetailsService | SecurityConfig           │    │  │
│  │  └──────────────────────────────────────────────────────┘    │  │
│  └──────────────────────────────────────────────────────────────┘  │
│                           │                                         │
│  ┌────────────────────────▼─────────────────────────────────────┐  │
│  │           Entity Layer (Domain Models)                       │  │
│  │  ┌──────────────┐ ┌──────────────┐ ┌──────────────┐          │  │
│  │  │User          │ │ChitFund      │ │Payment       │          │  │
│  │  └──────────────┘ └──────────────┘ └──────────────┘          │  │
│  │  ┌──────────────┐                                             │  │
│  │  │Participant   │                                             │  │
│  │  └──────────────┘                                             │  │
│  └──────────────────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────────────────┘
                                  │
                                  │ JDBC/JPA
                                  │
┌─────────────────────────────────────────────────────────────────────┐
│                    MySQL Database (Port 3306)                       │
├─────────────────────────────────────────────────────────────────────┤
│                                                                     │
│  ┌──────────────────────────────────────────────────────────────┐  │
│  │               Database Tables                                │  │
│  │  ┌──────────────┐ ┌──────────────┐ ┌──────────────┐          │  │
│  │  │users         │ │chit_funds    │ │payments      │          │  │
│  │  │              │ │              │ │              │          │  │
│  │  │id (PK)       │ │id (PK)       │ │id (PK)       │          │  │
│  │  │name          │ │name          │ │amount        │          │  │
│  │  │email (UNIQUE)│ │amount        │ │payment_date  │          │  │
│  │  │password      │ │created_by(FK)│ │status        │          │  │
│  │  │role          │ │status        │ │participant.. │          │  │
│  │  │...           │ │...           │ │...           │          │  │
│  │  └──────────────┘ └──────────────┘ └──────────────┘          │  │
│  │                                                              │  │
│  │  ┌──────────────┐                                             │  │
│  │  │participants  │                                             │  │
│  │  │              │                                             │  │
│  │  │id (PK)       │                                             │  │
│  │  │user_id (FK)  │                                             │  │
│  │  │chit_fund...  │                                             │  │
│  │  │status        │                                             │  │
│  │  │...           │                                             │  │
│  │  └──────────────┘                                             │  │
│  └──────────────────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────────────────┘
```

## Data Flow Diagram

### Authentication Flow
```
User Input (Email/Password)
            │
            ▼
Frontend (Login Component)
            │
            ▼
HTTP POST /auth/login
            │
            ▼
Backend AuthController
            │
            ▼
AuthService.login()
            │
            ├─ Authenticate credentials
            ├─ Generate JWT tokens
            └─ Create AuthResponse
            │
            ▼
HTTP 200 + Tokens
            │
            ▼
Frontend stores tokens in localStorage
            │
            ▼
JwtInterceptor adds token to future requests
            │
            ▼
User authenticated ✅
```

### Create Chit Fund Flow
```
Admin clicks "Create Chit Fund"
            │
            ▼
ChitFundForm Component
            │
            ▼
User fills form & submits
            │
            ▼
HTTP POST /chit-funds
+ Bearer Token in Authorization header
            │
            ▼
JwtAuthenticationFilter validates token
            │
            ▼
AuthGuard checks admin role
            │
            ▼
ChitFundController.createChitFund()
            │
            ▼
ChitFundService.createChitFund()
            │
            ├─ Validate input
            ├─ Calculate end date
            └─ Set initial status
            │
            ▼
ChitFundRepository.save()
            │
            ▼
MySQL: INSERT into chit_funds
            │
            ▼
HTTP 201 Created + ChitFundDTO
            │
            ▼
Frontend navigates to chit-funds list
            │
            ▼
Display success message ✅
```

### Get Chit Funds Flow
```
User navigates to ChitFunds page
            │
            ▼
ChitFundListComponent.ngOnInit()
            │
            ▼
calls ChitFundService.getChitFunds()
            │
            ▼
HTTP GET /chit-funds
+ Bearer Token in Authorization header
            │
            ▼
JwtAuthenticationFilter validates token
            │
            ▼
ChitFundController.getChitFunds()
            │
            ▼
ChitFundService.getChitFunds()
            │
            ▼
ChitFundRepository.findAll()
            │
            ▼
MySQL: SELECT * FROM chit_funds
            │
            ▼
Returns List<ChitFund>
            │
            ▼
Convert to DTOs
            │
            ▼
HTTP 200 OK + ChitFundDTO[]
            │
            ▼
Frontend receives data (RxJS Observable)
            │
            ▼
Display in table ✅
```

## Component Hierarchy

```
AppComponent (Root)
│
├── NavigationBar
│   ├── Logo
│   ├── Menu Links
│   └── Logout Button
│
└── RouterOutlet
    │
    ├── Public Routes
    │   ├── LoginComponent
    │   │   ├── EmailInput
    │   │   ├── PasswordInput
    │   │   └── LoginButton
    │   │
    │   └── RegisterComponent
    │       ├── NameInput
    │       ├── EmailInput
    │       ├── PasswordInput
    │       ├── RoleSelector
    │       └── RegisterButton
    │
    └── Protected Routes (with AuthGuard)
        │
        ├── DashboardComponent
        │   ├── StatisticsCards
        │   ├── RecentChitFundsTable
        │   └── QuickActions
        │
        ├── ChitFundPages
        │   ├── ChitFundListComponent
        │   │   ├── FilterBar
        │   │   ├── ChitFundsTable
        │   │   └── CreateButton (Admin)
        │   │
        │   ├── ChitFundFormComponent
        │   │   ├── NameField
        │   │   ├── AmountField
        │   │   ├── DurationField
        │   │   └── ParticipantField
        │   │
        │   └── ChitFundDetailComponent
        │       ├── ChitFundInfo
        │       ├── ParticipantsList
        │       ├── PaymentsTable
        │       └── Actions
        │
        ├── ParticipantListComponent
        │   ├── ParticipantsTable
        │   ├── AddParticipantButton
        │   └── RemoveParticipantButton
        │
        ├── PaymentTrackingComponent
        │   ├── PaymentForm
        │   ├── PaymentsTable
        │   └── PaymentHistory
        │
        └── ReportsAnalyticsComponent
            ├── ReportCharts
            ├── AnalyticsCards
            └── ExportButton
```

## Service Interaction Diagram

```
Components
    │
    ├─────────────────────────────────────────────────┐
    │                                                 │
    ▼                                                 ▼
AuthService                                    ChitFundService
│                                               │
├─ login()              ◄──────────────────────┤─ createChitFund()
├─ register()           ◄──────────────────────┤─ getChitFunds()
├─ logout()             ◄──────────────────────┤─ getChitFundById()
├─ getAccessToken()     ◄──────────────────────┤─ updateChitFund()
└─ isAuthenticated()    ◄──────────────────────┤─ deleteChitFund()
                                                │
                                                └─ getChitFundsByUser()
                                                │
ParticipantService          PaymentService       │
│                           │                    │
├─ addParticipant()      ├─ recordPayment()     │
├─ getParticipants()     ├─ getPayments()       │
├─ removeParticipant()   ├─ getPaymentById()    │
└─ getParticipantById()  ├─ updatePaymentStatus()
                         └─ getOverduePayments()

    ▲                                                ▲
    │                                                │
    └────────────────────┬─────────────────────────┘
                         │
                    HTTP Client
                         │
                    JwtInterceptor
                         │
                  Spring Boot Backend
```

## Security Flow

```
1. User Login/Register
   │
   ├─ Form Validation (Frontend)
   │
   ├─ HTTP Request to /auth/login or /auth/register
   │
   ├─ Backend validates credentials
   │
   ├─ Generate JWT Tokens:
   │  ├─ Access Token (24h expiry)
   │  └─ Refresh Token (7d expiry)
   │
   ├─ Return tokens to frontend
   │
   ├─ Store tokens in localStorage
   │
   └─ User authenticated ✅

2. Subsequent API Calls
   │
   ├─ JwtInterceptor intercepts request
   │
   ├─ Add "Authorization: Bearer {token}" header
   │
   ├─ Send request to backend
   │
   ├─ JwtAuthenticationFilter validates token
   │
   ├─ Check token signature and expiry
   │
   ├─ Load user from UserDetailsService
   │
   ├─ Set authentication context
   │
   ├─ Route through AuthGuard (if protected)
   │
   ├─ Check user role (@PreAuthorize)
   │
   ├─ Grant access if authorized
   │
   └─ Return response ✅

3. Logout
   │
   ├─ Clear localStorage tokens
   │
   ├─ Redirect to login
   │
   └─ User logged out ✅
```

---

This architecture ensures:
- ✅ Clear separation of concerns
- ✅ Scalability
- ✅ Security
- ✅ Maintainability
- ✅ Testability
