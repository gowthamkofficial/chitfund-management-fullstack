import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Payment, PaymentRequest } from '@models/payment.model';

@Injectable({
  providedIn: 'root'
})
export class PaymentService {
  private apiUrl = 'http://localhost:8080/api/chit-funds';

  constructor(private http: HttpClient) { }

  recordPayment(chitFundId: number, installmentId: number, data: PaymentRequest): Observable<Payment> {
    return this.http.post<Payment>(
      `${this.apiUrl}/${chitFundId}/installments/${installmentId}/payments`,
      data
    );
  }

  getPaymentsByInstallment(chitFundId: number, installmentId: number): Observable<Payment[]> {
    return this.http.get<Payment[]>(
      `${this.apiUrl}/${chitFundId}/installments/${installmentId}/payments`
    );
  }

  getPaymentById(chitFundId: number, installmentId: number, paymentId: number): Observable<Payment> {
    return this.http.get<Payment>(
      `${this.apiUrl}/${chitFundId}/installments/${installmentId}/payments/${paymentId}`
    );
  }

  getPaymentsByParticipant(chitFundId: number, installmentId: number, participantId: number): Observable<Payment[]> {
    return this.http.get<Payment[]>(
      `${this.apiUrl}/${chitFundId}/installments/${installmentId}/payments/participant/${participantId}`
    );
  }

  updatePaymentStatus(
    chitFundId: number,
    installmentId: number,
    paymentId: number,
    status: string
  ): Observable<Payment> {
    return this.http.put<Payment>(
      `${this.apiUrl}/${chitFundId}/installments/${installmentId}/payments/${paymentId}/status/${status}`,
      {}
    );
  }

  getOverduePayments(chitFundId?: number): Observable<Payment[]> {
    if (chitFundId) {
      return this.http.get<Payment[]>(
        `${this.apiUrl}/${chitFundId}/installments/0/payments/overdue/chit-fund`
      );
    }
    // Return empty array if no chitFundId provided
    return this.http.get<Payment[]>(
      `${this.apiUrl}/1/installments/0/payments/overdue/chit-fund`
    );
  }
}
