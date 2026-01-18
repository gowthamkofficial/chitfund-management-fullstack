# Installments & Multiple Payment Schedule Implementation

## Overview
The application has been upgraded to support multiple installments per chit fund with flexible payment schedules. Each chit fund can now have multiple installments with different payment amounts for each participant.

## Key Changes

### Backend Entities

#### 1. **Installment Entity** (NEW)
- Tracks individual installments for a chit fund
- Contains: installment number, due date, and status
- Status can be: PENDING, COMPLETED, OVERDUE
- Each installment can have multiple payments from different participants

#### 2. **InstallmentFrequency Enum** (NEW)
- `MONTHLY` - Payments every month
- `BIMONTHLY` - Payments every 2 months
- `QUARTERLY` - Payments every 3 months
- `SEMIANNUAL` - Payments every 6 months
- `CUSTOM` - Custom gap specified in days

#### 3. **ChitFund Entity** (UPDATED)
- Added: `installmentFrequency` (enum)
- Added: `numberOfInstallments` (required)
- Added: `customGapDays` (for CUSTOM frequency)
- Added: `installments` relationship

#### 4. **Payment Entity** (UPDATED)
- Added: `installment` relationship (Foreign Key)
- Updated: `paymentDate` is now optional (set when payment is made)
- Updated: `dueDate` inherited from installment
- Updated: Status enum values: PENDING, PAID, OVERDUE, CANCELLED
- `amount` field now represents participant-specific amount for that installment

### Backend Services

#### 1. **InstallmentService** (NEW)
```java
Methods:
- generateInstallments(ChitFund) - Creates installment schedule based on frequency
- generatePaymentsForInstallments(ChitFund, List<Participant>) - Creates payment records
- getInstallmentsByChitFund(Long) - Retrieves all installments
- getInstallmentById(Long) - Get specific installment
- updateInstallmentStatus(Long, String) - Update status
- getOverdueInstallments(Long) - Get overdue installments
- checkAndUpdateOverdueInstallments(Long) - Check and mark overdue
```

#### 2. **ChitFundService** (UPDATED)
- Now calls `InstallmentService.generateInstallments()` when creating chit fund
- Automatically generates payment records for all participants for all installments

#### 3. **PaymentService** (UPDATED)
- Updated to work with installments
- `recordPayment()` now takes `installmentId` parameter
- New method: `getPaymentsByInstallment()`
- New method: `getPaymentsByInstallmentAndParticipant()`

### Backend Controllers

#### 1. **InstallmentController** (NEW)
```
Endpoints:
GET    /chit-funds/{chitFundId}/installments - Get all installments
GET    /chit-funds/{chitFundId}/installments/{installmentId} - Get specific installment
GET    /chit-funds/{chitFundId}/installments/overdue - Get overdue installments
PUT    /chit-funds/{chitFundId}/installments/{installmentId}/status/{status} - Update status
POST   /chit-funds/{chitFundId}/installments/check-overdue - Check overdue status
```

#### 2. **PaymentController** (UPDATED)
```
Endpoints Updated:
POST   /chit-funds/{chitFundId}/installments/{installmentId}/payments - Record payment
GET    /chit-funds/{chitFundId}/installments/{installmentId}/payments - Get payments
GET    /chit-funds/{chitFundId}/installments/{installmentId}/payments/{paymentId}
GET    /chit-funds/{chitFundId}/installments/{installmentId}/payments/participant/{participantId}
PUT    /chit-funds/{chitFundId}/installments/{installmentId}/payments/{paymentId}/status/{status}
GET    /chit-funds/{chitFundId}/installments/0/payments/overdue/chit-fund
```

### Frontend Models

#### 1. **ChitFund Model** (UPDATED)
```typescript
interface ChitFund {
  // ... existing fields
  installmentFrequency: InstallmentFrequency;
  numberOfInstallments: number;
  customGapDays?: number;
}

interface Installment {
  id: number;
  chitFundId: number;
  installmentNumber: number;
  dueDate: string;
  status: 'PENDING' | 'COMPLETED' | 'OVERDUE';
  createdAt: string;
  updatedAt: string;
}

type InstallmentFrequency = 'MONTHLY' | 'BIMONTHLY' | 'QUARTERLY' | 'SEMIANNUAL' | 'CUSTOM';
```

#### 2. **Payment Model** (UPDATED)
```typescript
interface Payment {
  id: number;
  installmentId: number;
  installmentNumber: number;
  participantId: number;
  participantName: string;
  chitFundId: number;
  amount: number;
  paymentDate: string;
  dueDate: string;
  status: 'PENDING' | 'PAID' | 'OVERDUE' | 'CANCELLED';
  remarks: string;
}
```

### Frontend Services

#### 1. **InstallmentService** (NEW)
- `getInstallments(chitFundId)` - Get all installments
- `getInstallmentById(chitFundId, installmentId)` - Get specific installment
- `getOverdueInstallments(chitFundId)` - Get overdue installments
- `updateInstallmentStatus(chitFundId, installmentId, status)` - Update status
- `checkOverdueInstallments(chitFundId)` - Check overdue

#### 2. **PaymentService** (UPDATED)
- Updated methods to use installmentId in API calls
- Now structured around installment-based payment tracking

### Frontend Components

#### 1. **ChitFundFormComponent** (UPDATED)
- Added new form fields:
  - `installmentFrequency` dropdown (MONTHLY, BIMONTHLY, etc.)
  - `numberOfInstallments` input
  - `customGapDays` input (visible only when CUSTOM is selected)
- Dynamic validation: `customGapDays` required only when frequency is CUSTOM
- Enhanced UI with separate sections for basic info and installment config

#### 2. **ChitFundFormComponent Template** (UPDATED)
- New section: "Installment Configuration"
- Frequency dropdown with all options
- Number of installments input
- Conditional custom gap days input
- Improved layout with grid and sections

## Database Schema Changes

### New Tables
- `installments` - Stores installment schedules

### Modified Tables
- `chit_funds` - Added columns:
  - `installment_frequency` (VARCHAR)
  - `number_of_installments` (INT)
  - `custom_gap_days` (INT, nullable)
  
- `payments` - Added/Modified columns:
  - `installment_id` (FOREIGN KEY) - NEW
  - `payment_date` (DATE, nullable) - CHANGED
  - `due_date` (DATE) - Now inherited from installment
  - Removed: old payment calculation logic

## Usage Example

### Creating a Chit Fund with Installments
```typescript
{
  "name": "Office Pool - 2024",
  "amount": 50000,
  "duration": 12,
  "startDate": "2024-01-01",
  "numberOfParticipants": 10,
  "installmentFrequency": "MONTHLY",
  "numberOfInstallments": 12,
  "customGapDays": null
}
```

This will:
1. Create a chit fund for ₹50,000
2. Generate 12 monthly installments starting from Jan 1, 2024
3. Automatically create 120 payment records (12 installments × 10 participants)
4. Each payment = ₹5,000 (50,000 ÷ 10 participants)

### Custom Interval Example
```typescript
{
  "installmentFrequency": "CUSTOM",
  "numberOfInstallments": 6,
  "customGapDays": 45  // Payments every 45 days
}
```

## Benefits

1. **Flexibility**: Support any payment frequency (monthly, quarterly, custom gaps)
2. **Scalability**: Each participant can have different payment amounts
3. **Tracking**: Individual installment tracking with status
4. **Automation**: Automatic payment record generation for all participants
5. **Overdue Management**: Automatic detection and marking of overdue installments

## Database Migrations

The application uses `ddl-auto: update` in Hibernate configuration, so new tables and columns will be created automatically on application startup.

## API Documentation

All new endpoints are documented in Swagger UI:
- Access at: http://localhost:8080/api/swagger-ui.html
- Look for "Installments" and updated "Payments" sections

## Testing Recommendations

1. Create a chit fund with MONTHLY frequency
2. Verify 12 installments are created
3. Check that payment records exist for all participants
4. Test updating installment status
5. Test custom gap frequency
6. Verify overdue installment detection

## Future Enhancements

1. Bulk payment recording for entire installments
2. Payment reminders based on installment due dates
3. Partial payment support
4. Payment reconciliation reports
5. Installment schedule visualization
