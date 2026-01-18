import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Participant, ParticipantRequest } from '@models/participant.model';

@Injectable({
  providedIn: 'root'
})
export class ParticipantService {
  private apiUrl = 'http://localhost:8080/api/chit-funds';

  constructor(private http: HttpClient) { }

  addParticipant(chitFundId: number, data: ParticipantRequest): Observable<Participant> {
    return this.http.post<Participant>(`${this.apiUrl}/${chitFundId}/participants`, data);
  }

  getParticipants(chitFundId: number): Observable<Participant[]> {
    return this.http.get<Participant[]>(`${this.apiUrl}/${chitFundId}/participants`);
  }

  getParticipantById(chitFundId: number, participantId: number): Observable<Participant> {
    return this.http.get<Participant>(`${this.apiUrl}/${chitFundId}/participants/${participantId}`);
  }

  removeParticipant(chitFundId: number, participantId: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${chitFundId}/participants/${participantId}`);
  }
}
