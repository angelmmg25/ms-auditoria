package cl.kiosko.ms_auditoria3.service;

import cl.kiosko.ms_auditoria3.DTO.UsuarioRequestDTO;
import cl.kiosko.ms_auditoria3.DTO.UsuarioResponseDTO;
import cl.kiosko.ms_auditoria3.exception.DuplicateResourceException;
import cl.kiosko.ms_auditoria3.exception.ResourceNotFoundException;
import cl.kiosko.ms_auditoria3.model.Usuario;
import cl.kiosko.ms_auditoria3.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository repository,
                          PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public UsuarioResponseDTO crear(UsuarioRequestDTO dto) {

        if (repository.existsByUsername(dto.getUsername())) {
            throw new DuplicateResourceException(
                    "El username ya está registrado: " + dto.getUsername()
            );
        }

        Usuario usuario = Usuario.builder()
                .username(dto.getUsername())
                .password(passwordEncoder.encode(dto.getPassword()))
                .rol(dto.getRol())
                .build();

        Usuario guardado = repository.save(usuario);

        return convertirAResponseDTO(guardado);
    }

    public List<UsuarioResponseDTO> listar() {
        return repository.findAll()
                .stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    public UsuarioResponseDTO obtener(Long id) {
        Usuario usuario = buscarEntidadPorId(id);

        return convertirAResponseDTO(usuario);
    }

    public UsuarioResponseDTO actualizar(Long id, UsuarioRequestDTO dto) {

        Usuario existente = buscarEntidadPorId(id);

        if (!existente.getUsername().equals(dto.getUsername())
                && repository.existsByUsername(dto.getUsername())) {
            throw new DuplicateResourceException(
                    "El username ya está registrado: " + dto.getUsername()
            );
        }

        existente.setUsername(dto.getUsername());
        existente.setPassword(passwordEncoder.encode(dto.getPassword()));
        existente.setRol(dto.getRol());

        Usuario actualizado = repository.save(existente);

        return convertirAResponseDTO(actualizado);
    }

    public void eliminar(Long id) {
        Usuario usuario = buscarEntidadPorId(id);

        repository.delete(usuario);
    }

    private Usuario buscarEntidadPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Usuario no encontrado con ID: " + id
                        )
                );
    }

    private UsuarioResponseDTO convertirAResponseDTO(Usuario usuario) {
        return UsuarioResponseDTO.builder()
                .id(usuario.getId())
                .username(usuario.getUsername())
                .rol(usuario.getRol())
                .build();
    }
}