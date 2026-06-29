package cl.kiosko.ms_auditoria3.controller;

import cl.kiosko.ms_auditoria3.DTO.AuditoriaRequestDTO;
import cl.kiosko.ms_auditoria3.DTO.AuditoriaResponseDTO;
import cl.kiosko.ms_auditoria3.service.AuditoriaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/auditorias")
@Tag(name = "Auditorías", description = "Gestión de auditorías del sistema")
@SecurityRequirement(name = "bearerAuth")
public class AuditoriaController {

    private final AuditoriaService service;

    public AuditoriaController(AuditoriaService service) {
        this.service = service;
    }

    @Operation(summary = "Crear auditoría", description = "Registra una nueva auditoría en el sistema")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Auditoría creada correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "401", description = "Token no enviado o inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado")
    })
    @PostMapping
    public ResponseEntity<AuditoriaResponseDTO> crear(
            @Valid @RequestBody AuditoriaRequestDTO dto) {

        AuditoriaResponseDTO response = service.crear(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(
            summary = "Registrar evento de auditoría",
            description = "Recibe y registra un evento de auditoría enviado desde otro microservicio"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Evento de auditoría registrado correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "401", description = "Token no enviado o inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado")
    })
    @PostMapping("/evento")
    public ResponseEntity<AuditoriaResponseDTO> registrarEvento(
            @Valid @RequestBody AuditoriaRequestDTO dto) {

        AuditoriaResponseDTO response = service.registrarEvento(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Listar auditorías", description = "Obtiene todas las auditorías registradas")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Auditorías obtenidas correctamente"),
            @ApiResponse(responseCode = "401", description = "Token no enviado o inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado")
    })
    @GetMapping
    public ResponseEntity<List<AuditoriaResponseDTO>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @Operation(summary = "Obtener auditoría por ID", description = "Obtiene una auditoría específica según su ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Auditoría encontrada"),
            @ApiResponse(responseCode = "404", description = "Auditoría no encontrada"),
            @ApiResponse(responseCode = "401", description = "Token no enviado o inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<AuditoriaResponseDTO> obtener(
            @Parameter(description = "ID de la auditoría", example = "1")
            @PathVariable Long id) {

        return ResponseEntity.ok(service.obtener(id));
    }

    @Operation(summary = "Actualizar auditoría", description = "Actualiza los datos de una auditoría existente")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Auditoría actualizada correctamente"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos"),
            @ApiResponse(responseCode = "404", description = "Auditoría no encontrada"),
            @ApiResponse(responseCode = "401", description = "Token no enviado o inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<AuditoriaResponseDTO> actualizar(
            @Parameter(description = "ID de la auditoría", example = "1")
            @PathVariable Long id,
            @Valid @RequestBody AuditoriaRequestDTO dto) {

        return ResponseEntity.ok(service.actualizar(id, dto));
    }

    @Operation(summary = "Eliminar auditoría", description = "Elimina una auditoría según su ID")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Auditoría eliminada correctamente"),
            @ApiResponse(responseCode = "404", description = "Auditoría no encontrada"),
            @ApiResponse(responseCode = "401", description = "Token no enviado o inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "ID de la auditoría", example = "1")
            @PathVariable Long id) {

        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Buscar auditorías por usuario", description = "Obtiene auditorías asociadas a un usuario específico")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Auditorías obtenidas correctamente"),
            @ApiResponse(responseCode = "401", description = "Token no enviado o inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado")
    })
    @GetMapping("/usuario/{usuario}")
    public ResponseEntity<List<AuditoriaResponseDTO>> buscarPorUsuario(
            @Parameter(description = "Nombre del usuario", example = "angel")
            @PathVariable String usuario) {

        return ResponseEntity.ok(service.buscarPorUsuario(usuario));
    }

    @Operation(summary = "Buscar auditorías por estado", description = "Obtiene auditorías filtradas por estado")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Auditorías obtenidas correctamente"),
            @ApiResponse(responseCode = "401", description = "Token no enviado o inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado")
    })
    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<AuditoriaResponseDTO>> buscarPorEstado(
            @Parameter(description = "Estado de la auditoría", example = "OK")
            @PathVariable String estado) {

        return ResponseEntity.ok(service.buscarPorEstado(estado));
    }

    @Operation(summary = "Buscar auditorías por entidad", description = "Obtiene auditorías filtradas por entidad")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Auditorías obtenidas correctamente"),
            @ApiResponse(responseCode = "401", description = "Token no enviado o inválido"),
            @ApiResponse(responseCode = "403", description = "Acceso denegado")
    })
    @GetMapping("/entidad/{entidad}")
    public ResponseEntity<List<AuditoriaResponseDTO>> buscarPorEntidad(
            @Parameter(description = "Entidad auditada", example = "Usuario")
            @PathVariable String entidad) {

        return ResponseEntity.ok(service.buscarPorEntidad(entidad));
    }
}