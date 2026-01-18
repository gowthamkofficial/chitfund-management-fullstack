export interface Participant {
  id: number;
  userId: number;
  userName: string;
  userEmail: string;
  chitFundId: number;
  status: 'ACTIVE' | 'INACTIVE' | 'REMOVED';
}

export interface ParticipantRequest {
  userId: number;
  chitFundId: number;
}
