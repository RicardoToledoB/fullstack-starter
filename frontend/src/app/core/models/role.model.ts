export interface RoleRequest {
  name: string;
  description?: string;
  active?: boolean;
}

export interface RoleResponse {
  id: number;
  name: string;
  description: string;
  active: boolean;
  createdAt: string;
  updatedAt: string;
}
