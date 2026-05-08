package cl.empresa.proyecto.service;

import cl.empresa.proyecto.dto.auth.AuthResponseDTO;
import cl.empresa.proyecto.dto.auth.LoginRequestDTO;
import cl.empresa.proyecto.dto.auth.RecoverPasswordDTO;

public interface AuthService {
    AuthResponseDTO login(LoginRequestDTO request);
    void recoverPassword(RecoverPasswordDTO request);
}
