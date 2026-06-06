package cl.kiosko.ms_auditoria3.controller;

import cl.kiosko.ms_auditoria3.DTO.AuditoriaRequestDTO;
import cl.kiosko.ms_auditoria3.DTO.AuditoriaResponseDTO;
import cl.kiosko.ms_auditoria3.service.AuditoriaService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/auditorias")
public class AuditoriaController {

    private final AuditoriaService service;

    public AuditoriaController(AuditoriaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<AuditoriaResponseDTO> crear(
            @Valid @RequestBody AuditoriaRequestDTO dto) {

        AuditoriaResponseDTO response = service.registrar(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<AuditoriaResponseDTO>> listar() {

        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuditoriaResponseDTO> obtener(
            @PathVariable Long id) {

        return ResponseEntity.ok(service.obtener(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AuditoriaResponseDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody AuditoriaRequestDTO dto) {

        return ResponseEntity.ok(service.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        service.eliminar(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/usuario/{usuario}")
    public ResponseEntity<List<AuditoriaResponseDTO>> buscarPorUsuario(
            @PathVariable String usuario) {

        return ResponseEntity.ok(service.buscarPorUsuario(usuario));
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<AuditoriaResponseDTO>> buscarPorEstado(
            @PathVariable String estado) {

        return ResponseEntity.ok(service.buscarPorEstado(estado));
    }

    @GetMapping("/entidad/{entidad}")
    public ResponseEntity<List<AuditoriaResponseDTO>> buscarPorEntidad(
            @PathVariable String entidad) {

        return ResponseEntity.ok(service.buscarPorEntidad(entidad));
    }
}
