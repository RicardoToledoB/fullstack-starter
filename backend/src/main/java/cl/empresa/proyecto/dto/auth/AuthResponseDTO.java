package cl.empresa.proyecto.dto.auth;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponseDTO {
    private String token;
    private String type;
    private Long userId;
    private String username;
    private String fullName;
    private String role;
}
