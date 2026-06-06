package cl.kiosko.ms_auditoria3.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioRequestDTO {

    @NotBlank(message = "El username es obligatorio")
    @Size(max = 50,
            message = "El username no puede superar los 50 caracteres")
    private String username;

    @NotBlank(message = "La contraseña es obligatoria")
    @Size(min = 4, max = 100,
            message = "La contraseña debe tener entre 4 y 100 caracteres")
    private String password;

    @NotBlank(message = "El rol es obligatorio")
    @Size(max = 30,
            message = "El rol no puede superar los 30 caracteres")
    private String rol;
}
