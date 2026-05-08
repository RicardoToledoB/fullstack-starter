package cl.empresa.proyecto.service.impl;

import cl.empresa.proyecto.dto.user.UserRequestDTO;
import cl.empresa.proyecto.dto.user.UserResponseDTO;
import cl.empresa.proyecto.dto.user.UserUpdateDTO;
import cl.empresa.proyecto.entity.RoleEntity;
import cl.empresa.proyecto.entity.UserEntity;
import cl.empresa.proyecto.exception.BadRequestException;
import cl.empresa.proyecto.exception.ResourceNotFoundException;
import cl.empresa.proyecto.repository.RoleRepository;
import cl.empresa.proyecto.repository.UserRepository;
import cl.empresa.proyecto.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponseDTO create(UserRequestDTO request) {
        if (userRepository.existsByEmailAndDeletedAtIsNull(request.getEmail())) {
            throw new BadRequestException("Ya existe un usuario con ese correo");
        }
        if (userRepository.existsByRutAndDeletedAtIsNull(request.getRut())) {
            throw new BadRequestException("Ya existe un usuario con ese RUT");
        }

        RoleEntity role = roleRepository.findById(request.getRoleId())
                .orElseThrow(() -> new ResourceNotFoundException("Rol no encontrado"));

        UserEntity user = UserEntity.builder()
                .rut(request.getRut())
                .name(request.getName())
                .lastname(request.getLastname())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(role)
                .active(request.getActive() == null ? true : request.getActive())
                .build();

        return toResponse(userRepository.save(user));
    }

    @Override
    public UserResponseDTO update(Long id, UserUpdateDTO request) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));

        RoleEntity role = roleRepository.findById(request.getRoleId())
                .orElseThrow(() -> new ResourceNotFoundException("Rol no encontrado"));

        user.setName(request.getName());
        user.setLastname(request.getLastname());
        user.setEmail(request.getEmail());
        user.setRole(role);
        user.setActive(request.getActive() == null ? user.getActive() : request.getActive());

        return toResponse(userRepository.save(user));
    }

    @Override
    public UserResponseDTO findById(Long id) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));

        if (user.getDeletedAt() != null) {
            throw new ResourceNotFoundException("Usuario no encontrado");
        }

        return toResponse(user);
    }

    @Override
    public List<UserResponseDTO> findAll() {
        return userRepository.findByDeletedAtIsNull().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public void delete(Long id) {
        UserEntity user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
        user.setDeletedAt(LocalDateTime.now());
        userRepository.save(user);
    }

    private UserResponseDTO toResponse(UserEntity user) {
        return UserResponseDTO.builder()
                .id(user.getId())
                .rut(user.getRut())
                .name(user.getName())
                .lastname(user.getLastname())
                .email(user.getEmail())
                .active(user.getActive())
                .roleId(user.getRole().getId())
                .roleName(user.getRole().getName())
                .createdAt(user.getCreatedAt())
                .updatedAt(user.getUpdatedAt())
                .build();
    }
}
