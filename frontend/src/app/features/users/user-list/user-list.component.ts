import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';

import { MaterialModule } from '../../../shared/material/material.module';
import { UserService } from '../../../core/services/user.service';
import { UserResponse } from '../../../core/models/user.model';

@Component({
  selector: 'app-user-list',
  standalone: true,
  imports: [CommonModule, RouterLink, MaterialModule],
  templateUrl: './user-list.component.html',
  styleUrl: './user-list.component.scss'
})
export class UserListComponent implements OnInit {

  private readonly userService = inject(UserService);

  displayedColumns = ['id', 'rut', 'name', 'email', 'roleName', 'active'];
  users: UserResponse[] = [];

  ngOnInit(): void {
    this.userService.findAll().subscribe({
      next: response => this.users = response
    });
  }
}
