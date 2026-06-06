package cl.kiosko.ms_auditoria3.DTO;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuditoriaResponseDTO {

    private Long id;

    private String entidad;

    private String accion;

    private String usuario;

    private String estado;

    private String detalle;

    private LocalDateTime fecha;
}