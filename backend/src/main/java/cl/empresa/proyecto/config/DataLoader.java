package cl.empresa.proyecto.config;

import cl.empresa.proyecto.entity.RoleEntity;
import cl.empresa.proyecto.entity.UserEntity;
import cl.empresa.proyecto.repository.RoleRepository;
import cl.empresa.proyecto.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class DataLoader {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner initData() {
        return args -> {
            RoleEntity adminRole = roleRepository.findByNameAndDeletedAtIsNull("ADMIN")
                    .orElseGet(() -> roleRepository.save(RoleEntity.builder()
                            .name("ADMIN")
                            .description("Administrador del sistema")
                            .active(true)
                            .build()));

            roleRepository.findByNameAndDeletedAtIsNull("ADMINISTRATIVO")
                    .orElseGet(() -> roleRepository.save(RoleEntity.builder()
                            .name("ADMINISTRATIVO")
                            .description("Usuario administrativo")
                            .active(true)
                            .build()));

            roleRepository.findByNameAndDeletedAtIsNull("SUPERVISOR")
                    .orElseGet(() -> roleRepository.save(RoleEntity.builder()
                            .name("SUPERVISOR")
                            .description("Usuario supervisor")
                            .active(true)
                            .build()));

            roleRepository.findByNameAndDeletedAtIsNull("JEFATURA")
                    .orElseGet(() -> roleRepository.save(RoleEntity.builder()
                            .name("JEFATURA")
                            .description("Usuario jefatura")
                            .active(true)
                            .build()));

            if (!userRepository.existsByEmailAndDeletedAtIsNull("admin@correo.cl")) {
                userRepository.save(UserEntity.builder()
                        .rut("11111111-1")
                        .name("Administrador")
                        .lastname("Sistema")
                        .email("admin@correo.cl")
                        .password(passwordEncoder.encode("12345678"))
                        .role(adminRole)
                        .active(true)
                        .build());
            }
        };
    }
}
