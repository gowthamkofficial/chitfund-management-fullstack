import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { ChitFund, ChitFundRequest } from '@models/chitfund.model';

@Injectable({
  providedIn: 'root'
})
export class ChitFundService {
  private apiUrl = 'http://localhost:8080/api/chit-funds';

  constructor(private http: HttpClient) { }

  createChitFund(data: ChitFundRequest): Observable<ChitFund> {
    return this.http.post<ChitFund>(this.apiUrl, data);
  }

  getChitFunds(): Observable<ChitFund[]> {
    return this.http.get<ChitFund[]>(this.apiUrl);
  }

  getChitFundById(id: number): Observable<ChitFund> {
    return this.http.get<ChitFund>(`${this.apiUrl}/${id}`);
  }

  getChitFundsByUser(userId: number): Observable<ChitFund[]> {
    return this.http.get<ChitFund[]>(`${this.apiUrl}/user/${userId}`);
  }

  updateChitFund(id: number, data: ChitFundRequest): Observable<ChitFund> {
    return this.http.put<ChitFund>(`${this.apiUrl}/${id}`, data);
  }

  deleteChitFund(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}
