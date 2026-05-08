package cl.empresa.proyecto.service;

import cl.empresa.proyecto.dto.user.UserRequestDTO;
import cl.empresa.proyecto.dto.user.UserResponseDTO;
import cl.empresa.proyecto.dto.user.UserUpdateDTO;

import java.util.List;

public interface UserService {
    UserResponseDTO create(UserRequestDTO request);
    UserResponseDTO update(Long id, UserUpdateDTO request);
    UserResponseDTO findById(Long id);
    List<UserResponseDTO> findAll();
    void delete(Long id);
}
