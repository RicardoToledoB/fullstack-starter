package cl.empresa.proyecto.dto.auth;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RecoverPasswordDTO {

    @NotBlank(message = "Debe ingresar el RUT o correo del usuario")
    private String username;
}
