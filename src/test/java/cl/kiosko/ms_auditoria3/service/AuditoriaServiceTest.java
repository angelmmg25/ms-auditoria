package cl.kiosko.ms_auditoria3.service;

import cl.kiosko.ms_auditoria3.DTO.AuditoriaRequestDTO;
import cl.kiosko.ms_auditoria3.DTO.AuditoriaResponseDTO;
import cl.kiosko.ms_auditoria3.exception.ResourceNotFoundException;
import cl.kiosko.ms_auditoria3.model.Auditoria;
import cl.kiosko.ms_auditoria3.repository.AuditoriaRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class AuditoriaServiceTest {

    @Test
    void crearDebeGuardarAuditoria() {
        AuditoriaRepository repository = Mockito.mock(AuditoriaRepository.class);
        AuditoriaService service = new AuditoriaService(repository);

        AuditoriaRequestDTO dto = new AuditoriaRequestDTO();
        dto.setEntidad("Usuario");
        dto.setAccion("CREAR");
        dto.setUsuario("angel");
        dto.setEstado("OK");
        dto.setDetalle("Usuario creado");

        Auditoria guardada = Auditoria.builder()
                .id(1L)
                .entidad("Usuario")
                .accion("CREAR")
                .usuario("angel")
                .estado("OK")
                .detalle("Usuario creado")
                .build();

        Mockito.when(repository.save(Mockito.any(Auditoria.class)))
                .thenReturn(guardada);

        AuditoriaResponseDTO response = service.crear(dto);

        assertEquals(1L, response.getId());
        assertEquals("Usuario", response.getEntidad());
        assertEquals("CREAR", response.getAccion());
        assertEquals("angel", response.getUsuario());
        assertEquals("OK", response.getEstado());
    }

    @Test
    void listarDebeRetornarAuditorias() {
        AuditoriaRepository repository = Mockito.mock(AuditoriaRepository.class);
        AuditoriaService service = new AuditoriaService(repository);

        Auditoria auditoria = Auditoria.builder()
                .id(1L)
                .entidad("Usuario")
                .accion("LOGIN")
                .usuario("angel")
                .estado("OK")
                .detalle("Login correcto")
                .build();

        Mockito.when(repository.findAll())
                .thenReturn(List.of(auditoria));

        List<AuditoriaResponseDTO> response = service.listar();

        assertEquals(1, response.size());
        assertEquals("Usuario", response.get(0).getEntidad());
        assertEquals("LOGIN", response.get(0).getAccion());
    }

    @Test
    void obtenerDebeRetornarAuditoriaPorId() {
        AuditoriaRepository repository = Mockito.mock(AuditoriaRepository.class);
        AuditoriaService service = new AuditoriaService(repository);

        Auditoria auditoria = Auditoria.builder()
                .id(1L)
                .entidad("Usuario")
                .accion("LOGIN")
                .usuario("angel")
                .estado("OK")
                .detalle("Login correcto")
                .build();

        Mockito.when(repository.findById(1L))
                .thenReturn(Optional.of(auditoria));

        AuditoriaResponseDTO response = service.obtener(1L);

        assertEquals(1L, response.getId());
        assertEquals("Usuario", response.getEntidad());
    }

    @Test
    void obtenerDebeLanzarExcepcionSiNoExiste() {
        AuditoriaRepository repository = Mockito.mock(AuditoriaRepository.class);
        AuditoriaService service = new AuditoriaService(repository);

        Mockito.when(repository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> service.obtener(99L));
    }

    @Test
    void buscarPorUsuarioDebeRetornarAuditorias() {
        AuditoriaRepository repository = Mockito.mock(AuditoriaRepository.class);
        AuditoriaService service = new AuditoriaService(repository);

        Auditoria auditoria = Auditoria.builder()
                .id(1L)
                .entidad("Usuario")
                .accion("LOGIN")
                .usuario("angel")
                .estado("OK")
                .detalle("Login correcto")
                .build();

        Mockito.when(repository.findByUsuario("angel"))
                .thenReturn(List.of(auditoria));

        List<AuditoriaResponseDTO> response = service.buscarPorUsuario("angel");

        assertEquals(1, response.size());
        assertEquals("angel", response.get(0).getUsuario());
    }
}