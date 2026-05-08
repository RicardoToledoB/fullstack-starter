import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router } from '@angular/router';

import { MaterialModule } from '../../../shared/material/material.module';
import { UserService } from '../../../core/services/user.service';

@Component({
  selector: 'app-user-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, MaterialModule],
  templateUrl: './user-form.component.html',
  styleUrl: './user-form.component.scss'
})
export class UserFormComponent {

  private readonly fb = inject(FormBuilder);
  private readonly router = inject(Router);
  private readonly userService = inject(UserService);

  form = this.fb.group({
    rut: ['', [Validators.required]],
    name: ['', [Validators.required]],
    lastname: ['', [Validators.required]],
    email: ['', [Validators.required, Validators.email]],
    password: ['', [Validators.required, Validators.minLength(8)]],
    roleId: [1, [Validators.required]],
    active: [true]
  });

  save(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }

    this.userService.create({
      rut: this.form.value.rut ?? '',
      name: this.form.value.name ?? '',
      lastname: this.form.value.lastname ?? '',
      email: this.form.value.email ?? '',
      password: this.form.value.password ?? '',
      roleId: Number(this.form.value.roleId),
      active: Boolean(this.form.value.active)
    }).subscribe({
      next: () => this.router.navigate(['/users'])
    });
  }
}
