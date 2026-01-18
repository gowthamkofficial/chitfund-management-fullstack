import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Installment } from '@models/chitfund.model';

@Injectable({
  providedIn: 'root'
})
export class InstallmentService {
  private apiUrl = 'http://localhost:8080/api/chit-funds';

  constructor(private http: HttpClient) { }

  getInstallments(chitFundId: number): Observable<Installment[]> {
    return this.http.get<Installment[]>(`${this.apiUrl}/${chitFundId}/installments`);
  }

  getInstallmentById(chitFundId: number, installmentId: number): Observable<Installment> {
    return this.http.get<Installment>(`${this.apiUrl}/${chitFundId}/installments/${installmentId}`);
  }

  getOverdueInstallments(chitFundId: number): Observable<Installment[]> {
    return this.http.get<Installment[]>(`${this.apiUrl}/${chitFundId}/installments/overdue`);
  }

  updateInstallmentStatus(chitFundId: number, installmentId: number, status: string): Observable<void> {
    return this.http.put<void>(
      `${this.apiUrl}/${chitFundId}/installments/${installmentId}/status/${status}`,
      {}
    );
  }

  checkOverdueInstallments(chitFundId: number): Observable<void> {
    return this.http.post<void>(
      `${this.apiUrl}/${chitFundId}/installments/check-overdue`,
      {}
    );
  }
}
