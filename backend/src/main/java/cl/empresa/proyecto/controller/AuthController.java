package cl.empresa.proyecto.controller;

import cl.empresa.proyecto.dto.auth.AuthResponseDTO;
import cl.empresa.proyecto.dto.auth.LoginRequestDTO;
import cl.empresa.proyecto.dto.auth.RecoverPasswordDTO;
import cl.empresa.proyecto.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@Valid @RequestBody LoginRequestDTO request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/recover-password")
    public ResponseEntity<Void> recoverPassword(@Valid @RequestBody RecoverPasswordDTO request) {
        authService.recoverPassword(request);
        return ResponseEntity.ok().build();
    }
}
