package cl.kiosko.ms_auditoria3.service;

import cl.kiosko.ms_auditoria3.DTO.AuditoriaRequestDTO;
import cl.kiosko.ms_auditoria3.DTO.AuditoriaResponseDTO;
import cl.kiosko.ms_auditoria3.exception.ResourceNotFoundException;
import cl.kiosko.ms_auditoria3.model.Auditoria;
import cl.kiosko.ms_auditoria3.repository.AuditoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuditoriaService {

    private final AuditoriaRepository repository;

    public AuditoriaService(AuditoriaRepository repository) {
        this.repository = repository;
    }

    public AuditoriaResponseDTO crear(AuditoriaRequestDTO dto) {

        Auditoria auditoria = Auditoria.builder()
                .entidad(dto.getEntidad())
                .accion(dto.getAccion())
                .usuario(dto.getUsuario())
                .estado(dto.getEstado())
                .detalle(dto.getDetalle())
                .build();

        Auditoria guardada = repository.save(auditoria);

        return convertirAResponseDTO(guardada);
    }

    public AuditoriaResponseDTO registrarEvento(AuditoriaRequestDTO dto) {

        Auditoria auditoria = Auditoria.builder()
                .entidad(dto.getEntidad())
                .accion(dto.getAccion())
                .usuario(dto.getUsuario())
                .estado(dto.getEstado())
                .detalle(dto.getDetalle())
                .build();

        Auditoria guardada = repository.save(auditoria);

        return convertirAResponseDTO(guardada);
    }

    public List<AuditoriaResponseDTO> listar() {
        return repository.findAll()
                .stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    public AuditoriaResponseDTO obtener(Long id) {
        Auditoria auditoria = buscarEntidadPorId(id);
        return convertirAResponseDTO(auditoria);
    }

    public AuditoriaResponseDTO actualizar(Long id, AuditoriaRequestDTO dto) {

        Auditoria existente = buscarEntidadPorId(id);

        existente.setEntidad(dto.getEntidad());
        existente.setAccion(dto.getAccion());
        existente.setUsuario(dto.getUsuario());
        existente.setEstado(dto.getEstado());
        existente.setDetalle(dto.getDetalle());

        Auditoria actualizada = repository.save(existente);

        return convertirAResponseDTO(actualizada);
    }

    public void eliminar(Long id) {
        Auditoria auditoria = buscarEntidadPorId(id);
        repository.delete(auditoria);
    }

    public List<AuditoriaResponseDTO> buscarPorUsuario(String usuario) {
        return repository.findByUsuario(usuario)
                .stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    public List<AuditoriaResponseDTO> buscarPorEstado(String estado) {
        return repository.findByEstado(estado)
                .stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    public List<AuditoriaResponseDTO> buscarPorEntidad(String entidad) {
        return repository.findByEntidad(entidad)
                .stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    private Auditoria buscarEntidadPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Auditoría no encontrada con ID: " + id
                        )
                );
    }

    private AuditoriaResponseDTO convertirAResponseDTO(Auditoria auditoria) {
        return AuditoriaResponseDTO.builder()
                .id(auditoria.getId())
                .entidad(auditoria.getEntidad())
                .accion(auditoria.getAccion())
                .usuario(auditoria.getUsuario())
                .estado(auditoria.getEstado())
                .detalle(auditoria.getDetalle())
                .fecha(auditoria.getFecha())
                .build();
    }
}