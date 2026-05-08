import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';

import { MaterialModule } from '../../../shared/material/material.module';
import { TaskService } from '../../../core/services/task.service';
import { TaskResponse } from '../../../core/models/task.model';

@Component({
  selector: 'app-task-list',
  standalone: true,
  imports: [CommonModule, RouterLink, MaterialModule],
  templateUrl: './task-list.component.html',
  styleUrl: './task-list.component.scss'
})
export class TaskListComponent implements OnInit {

  private readonly taskService = inject(TaskService);

  displayedColumns = ['id', 'title', 'state', 'userFullName', 'actions'];
  tasks: TaskResponse[] = [];

  ngOnInit(): void {
    this.loadTasks();
  }

  loadTasks(): void {
    this.taskService.findAll().subscribe({
      next: response => this.tasks = response
    });
  }

  deleteTask(id: number): void {
    if (!confirm('¿Seguro que desea eliminar esta tarea?')) {
      return;
    }

    this.taskService.delete(id).subscribe({
      next: () => this.loadTasks()
    });
  }
}
