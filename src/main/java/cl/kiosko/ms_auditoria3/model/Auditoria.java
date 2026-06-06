package cl.kiosko.ms_auditoria3.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "auditorias")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Auditoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_auditoria")
    private Long id;

    @NotBlank(message = "La entidad es obligatoria")
    @Column(name = "entidad", nullable = false, length = 100)
    private String entidad;

    @NotBlank(message = "La acción es obligatoria")
    @Column(name = "accion", nullable = false, length = 100)
    private String accion;

    @NotBlank(message = "El usuario es obligatorio")
    @Column(name = "usuario", nullable = false, length = 100)
    private String usuario;

    @NotBlank(message = "El estado es obligatorio")
    @Column(name = "estado", nullable = false, length = 50)
    private String estado;

    @Column(name = "detalle", length = 500)
    private String detalle;

    @Column(name = "fecha", nullable = false, updatable = false)
    private LocalDateTime fecha;

    @PrePersist
    public void asignarFecha() {
        this.fecha = LocalDateTime.now();
    }
}