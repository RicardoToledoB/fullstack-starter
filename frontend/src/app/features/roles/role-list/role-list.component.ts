import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';

import { MaterialModule } from '../../../shared/material/material.module';
import { RoleService } from '../../../core/services/role.service';
import { RoleResponse } from '../../../core/models/role.model';

@Component({
  selector: 'app-role-list',
  standalone: true,
  imports: [CommonModule, MaterialModule],
  templateUrl: './role-list.component.html',
  styleUrl: './role-list.component.scss'
})
export class RoleListComponent implements OnInit {

  private readonly roleService = inject(RoleService);

  displayedColumns = ['id', 'name', 'description', 'active'];
  roles: RoleResponse[] = [];

  ngOnInit(): void {
    this.roleService.findAll().subscribe({
      next: response => this.roles = response
    });
  }
}
