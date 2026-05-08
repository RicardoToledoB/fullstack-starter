export interface LoginRequest {
  username: string;
  password: string;
}

export interface AuthResponse {
  token: string;
  type: string;
  userId: number;
  username: string;
  fullName: string;
  role: string;
}

export interface RecoverPasswordRequest {
  username: string;
}
