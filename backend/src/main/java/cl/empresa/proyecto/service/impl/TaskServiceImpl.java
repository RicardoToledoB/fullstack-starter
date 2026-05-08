package cl.empresa.proyecto.service.impl;

import cl.empresa.proyecto.dto.task.TaskRequestDTO;
import cl.empresa.proyecto.dto.task.TaskResponseDTO;
import cl.empresa.proyecto.entity.TaskEntity;
import cl.empresa.proyecto.entity.UserEntity;
import cl.empresa.proyecto.exception.ResourceNotFoundException;
import cl.empresa.proyecto.repository.TaskRepository;
import cl.empresa.proyecto.repository.UserRepository;
import cl.empresa.proyecto.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    @Override
    public TaskResponseDTO create(TaskRequestDTO request) {
        UserEntity user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));

        TaskEntity task = TaskEntity.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .state(request.getState())
                .user(user)
                .build();

        return toResponse(taskRepository.save(task));
    }

    @Override
    public TaskResponseDTO update(Long id, TaskRequestDTO request) {
        TaskEntity task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tarea no encontrada"));

        UserEntity user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setState(request.getState());
        task.setUser(user);

        return toResponse(taskRepository.save(task));
    }

    @Override
    public TaskResponseDTO findById(Long id) {
        TaskEntity task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tarea no encontrada"));

        if (task.getDeletedAt() != null) {
            throw new ResourceNotFoundException("Tarea no encontrada");
        }

        return toResponse(task);
    }

    @Override
    public List<TaskResponseDTO> findAll() {
        return taskRepository.findByDeletedAtIsNull().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public void delete(Long id) {
        TaskEntity task = taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tarea no encontrada"));
        task.setDeletedAt(LocalDateTime.now());
        taskRepository.save(task);
    }

    private TaskResponseDTO toResponse(TaskEntity task) {
        return TaskResponseDTO.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .state(task.getState())
                .userId(task.getUser().getId())
                .userFullName(task.getUser().getName() + " " + task.getUser().getLastname())
                .createdAt(task.getCreatedAt())
                .updatedAt(task.getUpdatedAt())
                .build();
    }
}
