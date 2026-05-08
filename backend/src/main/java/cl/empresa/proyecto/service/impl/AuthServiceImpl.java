package cl.empresa.proyecto.service.impl;

import cl.empresa.proyecto.dto.auth.AuthResponseDTO;
import cl.empresa.proyecto.dto.auth.LoginRequestDTO;
import cl.empresa.proyecto.dto.auth.RecoverPasswordDTO;
import cl.empresa.proyecto.entity.UserEntity;
import cl.empresa.proyecto.exception.ResourceNotFoundException;
import cl.empresa.proyecto.repository.UserRepository;
import cl.empresa.proyecto.security.JwtService;
import cl.empresa.proyecto.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    @Override
    public AuthResponseDTO login(LoginRequestDTO request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        UserEntity user = userRepository.findByEmailAndDeletedAtIsNull(request.getUsername())
                .orElseGet(() -> userRepository.findByRutAndDeletedAtIsNull(request.getUsername())
                        .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado")));

        User springUser = new User(
                user.getEmail(),
                user.getPassword(),
                List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().getName()))
        );

        String token = jwtService.generateToken(springUser);

        return AuthResponseDTO.builder()
                .token(token)
                .type("Bearer")
                .userId(user.getId())
                .username(user.getEmail())
                .fullName(user.getName() + " " + user.getLastname())
                .role(user.getRole().getName())
                .build();
    }

    @Override
    public void recoverPassword(RecoverPasswordDTO request) {
        UserEntity user = userRepository.findByEmailAndDeletedAtIsNull(request.getUsername())
                .orElseGet(() -> userRepository.findByRutAndDeletedAtIsNull(request.getUsername())
                        .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado")));

        String temporaryPassword = "Temp1234*";
        user.setPassword(passwordEncoder.encode(temporaryPassword));
        userRepository.save(user);

        // Aquí puedes integrar JavaMailSender para enviar temporaryPassword al correo del usuario.
    }
}
