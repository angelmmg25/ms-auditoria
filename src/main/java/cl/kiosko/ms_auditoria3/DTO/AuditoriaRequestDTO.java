package cl.kiosko.ms_auditoria3.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditoriaRequestDTO {

    @NotBlank(message = "La entidad es obligatoria")
    @Size(max = 100, message = "La entidad no puede superar los 100 caracteres")
    private String entidad;

    @NotBlank(message = "La acción es obligatoria")
    @Size(max = 100, message = "La acción no puede superar los 100 caracteres")
    private String accion;

    @NotBlank(message = "El usuario es obligatorio")
    @Size(max = 100, message = "El usuario no puede superar los 100 caracteres")
    private String usuario;

    @NotBlank(message = "El estado es obligatorio")
    @Size(max = 50, message = "El estado no puede superar los 50 caracteres")
    private String estado;

    @Size(max = 500, message = "El detalle no puede superar los 500 caracteres")
    private String detalle;
}
