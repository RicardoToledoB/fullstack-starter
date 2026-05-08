export interface TaskRequest {
  title: string;
  description?: string;
  state?: string;
  userId: number;
}

export interface TaskResponse {
  id: number;
  title: string;
  description: string;
  state: string;
  userId: number;
  userFullName: string;
  createdAt: string;
  updatedAt: string;
}
