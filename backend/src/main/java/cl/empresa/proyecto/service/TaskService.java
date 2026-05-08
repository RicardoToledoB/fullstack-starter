package cl.empresa.proyecto.service;

import cl.empresa.proyecto.dto.task.TaskRequestDTO;
import cl.empresa.proyecto.dto.task.TaskResponseDTO;

import java.util.List;

public interface TaskService {
    TaskResponseDTO create(TaskRequestDTO request);
    TaskResponseDTO update(Long id, TaskRequestDTO request);
    TaskResponseDTO findById(Long id);
    List<TaskResponseDTO> findAll();
    void delete(Long id);
}
