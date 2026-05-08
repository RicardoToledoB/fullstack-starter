package cl.empresa.proyecto.service;

import cl.empresa.proyecto.dto.role.RoleRequestDTO;
import cl.empresa.proyecto.dto.role.RoleResponseDTO;

import java.util.List;

public interface RoleService {
    RoleResponseDTO create(RoleRequestDTO request);
    RoleResponseDTO update(Long id, RoleRequestDTO request);
    RoleResponseDTO findById(Long id);
    List<RoleResponseDTO> findAll();
    void delete(Long id);
}
