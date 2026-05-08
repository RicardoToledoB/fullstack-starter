import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router } from '@angular/router';

import { MaterialModule } from '../../../shared/material/material.module';
import { TaskService } from '../../../core/services/task.service';

@Component({
  selector: 'app-task-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, MaterialModule],
  templateUrl: './task-form.component.html',
  styleUrl: './task-form.component.scss'
})
export class TaskFormComponent {

  private readonly fb = inject(FormBuilder);
  private readonly router = inject(Router);
  private readonly taskService = inject(TaskService);

  form = this.fb.group({
    title: ['', [Validators.required]],
    description: [''],
    state: ['PENDIENTE', [Validators.required]],
    userId: [1, [Validators.required]]
  });

  save(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }

    this.taskService.create({
      title: this.form.value.title ?? '',
      description: this.form.value.description ?? '',
      state: this.form.value.state ?? 'PENDIENTE',
      userId: Number(this.form.value.userId)
    }).subscribe({
      next: () => this.router.navigate(['/tasks'])
    });
  }
}
