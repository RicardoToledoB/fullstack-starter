package cl.empresa.proyecto.dto.role;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RoleRequestDTO {

    @NotBlank(message = "El nombre del rol es obligatorio")
    private String name;

    private String description;

    private Boolean active;
}
