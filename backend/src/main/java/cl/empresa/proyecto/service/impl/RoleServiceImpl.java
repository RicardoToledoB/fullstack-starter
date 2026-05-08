package cl.empresa.proyecto.service.impl;

import cl.empresa.proyecto.dto.role.RoleRequestDTO;
import cl.empresa.proyecto.dto.role.RoleResponseDTO;
import cl.empresa.proyecto.entity.RoleEntity;
import cl.empresa.proyecto.exception.BadRequestException;
import cl.empresa.proyecto.exception.ResourceNotFoundException;
import cl.empresa.proyecto.repository.RoleRepository;
import cl.empresa.proyecto.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    @Override
    public RoleResponseDTO create(RoleRequestDTO request) {
        if (roleRepository.existsByNameAndDeletedAtIsNull(request.getName())) {
            throw new BadRequestException("Ya existe un rol con ese nombre");
        }

        RoleEntity role = RoleEntity.builder()
                .name(request.getName())
                .description(request.getDescription())
                .active(request.getActive() == null ? true : request.getActive())
                .build();

        return toResponse(roleRepository.save(role));
    }

    @Override
    public RoleResponseDTO update(Long id, RoleRequestDTO request) {
        RoleEntity role = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rol no encontrado"));

        role.setName(request.getName());
        role.setDescription(request.getDescription());
        role.setActive(request.getActive() == null ? role.getActive() : request.getActive());

        return toResponse(roleRepository.save(role));
    }

    @Override
    public RoleResponseDTO findById(Long id) {
        RoleEntity role = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rol no encontrado"));

        if (role.getDeletedAt() != null) {
            throw new ResourceNotFoundException("Rol no encontrado");
        }

        return toResponse(role);
    }

    @Override
    public List<RoleResponseDTO> findAll() {
        return roleRepository.findByDeletedAtIsNull().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public void delete(Long id) {
        RoleEntity role = roleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rol no encontrado"));
        role.setDeletedAt(LocalDateTime.now());
        roleRepository.save(role);
    }

    private RoleResponseDTO toResponse(RoleEntity role) {
        return RoleResponseDTO.builder()
                .id(role.getId())
                .name(role.getName())
                .description(role.getDescription())
                .active(role.getActive())
                .createdAt(role.getCreatedAt())
                .updatedAt(role.getUpdatedAt())
                .build();
    }
}
