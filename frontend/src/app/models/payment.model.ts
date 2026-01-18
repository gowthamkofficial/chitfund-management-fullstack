export interface Payment {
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

export interface PaymentRequest {
  installmentId: number;
  participantId: number;
  chitFundId: number;
  amount: number;
  remarks?: string;
}

