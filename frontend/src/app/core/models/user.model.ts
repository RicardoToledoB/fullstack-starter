export interface UserRequest {
  rut: string;
  name: string;
  lastname: string;
  email: string;
  password: string;
  roleId: number;
  active?: boolean;
}

export interface UserUpdate {
  name: string;
  lastname: string;
  email: string;
  roleId: number;
  active?: boolean;
}

export interface UserResponse {
  id: number;
  rut: string;
  name: string;
  lastname: string;
  email: string;
  active: boolean;
  roleId: number;
  roleName: string;
  createdAt: string;
  updatedAt: string;
}
