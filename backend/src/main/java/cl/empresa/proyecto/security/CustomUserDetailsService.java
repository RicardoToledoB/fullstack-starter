package cl.empresa.proyecto.security;

import cl.empresa.proyecto.entity.UserEntity;
import cl.empresa.proyecto.exception.ResourceNotFoundException;
import cl.empresa.proyecto.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity user = userRepository.findByEmailAndDeletedAtIsNull(username)
                .orElseGet(() -> userRepository.findByRutAndDeletedAtIsNull(username)
                        .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado")));

        return new User(
                user.getEmail(),
                user.getPassword(),
                user.getActive(),
                true,
                true,
                true,
                List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().getName()))
        );
    }
}
