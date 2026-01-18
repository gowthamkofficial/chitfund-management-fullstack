export interface User {
  id: number;
  name: string;
  email: string;
  password?: string;
  role: 'ADMIN' | 'PARTICIPANT';
  isActive: boolean;
}

export interface AuthRequest {
  email: string;
  password: string;
}

export interface RegisterRequest {
  name: string;
  email: string;
  password: string;
  role: string;
}

export interface AuthResponse {
  accessToken: string;
  refreshToken: string;
  userId: number;
  email: string;
  name: string;
  role: string;
  tokenType: string;
}
