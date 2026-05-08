package cl.empresa.proyecto.dto.task;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TaskRequestDTO {

    @NotBlank(message = "El título es obligatorio")
    private String title;

    private String description;

    private String state;

    @NotNull(message = "El usuario es obligatorio")
    private Long userId;
}
