export type InstallmentFrequency = 'MONTHLY' | 'BIMONTHLY' | 'QUARTERLY' | 'SEMIANNUAL' | 'CUSTOM';

export interface ChitFund {
  id: number;
  name: string;
  amount: number;
  duration: number;
  startDate: string;
  endDate: string;
  numberOfParticipants: number;
  installmentFrequency: InstallmentFrequency;
  numberOfInstallments: number;
  customGapDays?: number;
  status: 'ACTIVE' | 'COMPLETED' | 'CANCELLED';
  createdBy: number;
  createdByName: string;
}

export interface Installment {
  id: number;
  chitFundId: number;
  installmentNumber: number;
  dueDate: string;
  status: 'PENDING' | 'COMPLETED' | 'OVERDUE';
  createdAt: string;
  updatedAt: string;
}

export interface ChitFundRequest {
  name: string;
  amount: number;
  duration: number;
  startDate: string;
  numberOfParticipants: number;
  installmentFrequency: InstallmentFrequency;
  numberOfInstallments: number;
  customGapDays?: number;
}
