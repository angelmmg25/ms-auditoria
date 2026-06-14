package cl.kiosko.ms_auditoria3.service;

import cl.kiosko.ms_auditoria3.DTO.UsuarioRequestDTO;
import cl.kiosko.ms_auditoria3.DTO.UsuarioResponseDTO;
import cl.kiosko.ms_auditoria3.exception.DuplicateResourceException;
import cl.kiosko.ms_auditoria3.exception.ResourceNotFoundException;
import cl.kiosko.ms_auditoria3.model.Usuario;
import cl.kiosko.ms_auditoria3.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioServiceTest {

    @Test
    void crearDebeGuardarUsuario() {
        UsuarioRepository repository = Mockito.mock(UsuarioRepository.class);
        PasswordEncoder passwordEncoder = Mockito.mock(PasswordEncoder.class);
        UsuarioService service = new UsuarioService(repository, passwordEncoder);

        UsuarioRequestDTO dto = new UsuarioRequestDTO();
        dto.setUsername("angel");
        dto.setPassword("1234");
        dto.setRol("ADMIN");

        Usuario guardado = Usuario.builder()
                .id(1L)
                .username("angel")
                .password("pass")
                .rol("ADMIN")
                .build();

        Mockito.when(repository.existsByUsername("angel")).thenReturn(false);
        Mockito.when(passwordEncoder.encode("1234")).thenReturn("pass");
        Mockito.when(repository.save(Mockito.any(Usuario.class))).thenReturn(guardado);

        UsuarioResponseDTO response = service.crear(dto);

        assertEquals(1L, response.getId());
        assertEquals("angel", response.getUsername());
        assertEquals("ADMIN", response.getRol());
    }

    @Test
    void crearDebeLanzarExcepcionSiUsernameExiste() {
        UsuarioRepository repository = Mockito.mock(UsuarioRepository.class);
        PasswordEncoder passwordEncoder = Mockito.mock(PasswordEncoder.class);
        UsuarioService service = new UsuarioService(repository, passwordEncoder);

        UsuarioRequestDTO dto = new UsuarioRequestDTO();
        dto.setUsername("angel");

        Mockito.when(repository.existsByUsername("angel")).thenReturn(true);

        assertThrows(DuplicateResourceException.class, () -> service.crear(dto));
    }

    @Test
    void listarDebeRetornarUsuarios() {
        UsuarioRepository repository = Mockito.mock(UsuarioRepository.class);
        PasswordEncoder passwordEncoder = Mockito.mock(PasswordEncoder.class);
        UsuarioService service = new UsuarioService(repository, passwordEncoder);

        Usuario usuario = Usuario.builder()
                .id(1L)
                .username("angel")
                .rol("ADMIN")
                .build();

        Mockito.when(repository.findAll()).thenReturn(List.of(usuario));

        List<UsuarioResponseDTO> response = service.listar();

        assertEquals(1, response.size());
        assertEquals("angel", response.get(0).getUsername());
    }

    @Test
    void obtenerDebeRetornarUsuarioPorId() {
        UsuarioRepository repository = Mockito.mock(UsuarioRepository.class);
        PasswordEncoder passwordEncoder = Mockito.mock(PasswordEncoder.class);
        UsuarioService service = new UsuarioService(repository, passwordEncoder);

        Usuario usuario = Usuario.builder()
                .id(1L)
                .username("angel")
                .rol("ADMIN")
                .build();

        Mockito.when(repository.findById(1L)).thenReturn(Optional.of(usuario));

        UsuarioResponseDTO response = service.obtener(1L);

        assertEquals(1L, response.getId());
        assertEquals("angel", response.getUsername());
    }

    @Test
    void obtenerDebeLanzarExcepcionSiNoExiste() {
        UsuarioRepository repository = Mockito.mock(UsuarioRepository.class);
        PasswordEncoder passwordEncoder = Mockito.mock(PasswordEncoder.class);
        UsuarioService service = new UsuarioService(repository, passwordEncoder);

        Mockito.when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.obtener(99L));
    }
}