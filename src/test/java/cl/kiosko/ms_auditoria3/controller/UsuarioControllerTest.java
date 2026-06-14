package cl.kiosko.ms_auditoria3.controller;

import cl.kiosko.ms_auditoria3.DTO.UsuarioRequestDTO;
import cl.kiosko.ms_auditoria3.DTO.UsuarioResponseDTO;
import cl.kiosko.ms_auditoria3.service.UsuarioService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class UsuarioControllerTest {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void crearDebeRetornarCreated() throws Exception {
        UsuarioService service = Mockito.mock(UsuarioService.class);
        UsuarioController controller = new UsuarioController(service);

        MockMvc mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .build();

        UsuarioRequestDTO request = new UsuarioRequestDTO();
        request.setUsername("angel");
        request.setPassword("1234");
        request.setRol("ADMIN");

        UsuarioResponseDTO response = UsuarioResponseDTO.builder()
                .id(1L)
                .username("angel")
                .rol("ADMIN")
                .build();

        Mockito.when(service.crear(Mockito.any(UsuarioRequestDTO.class)))
                .thenReturn(response);

        mockMvc.perform(post("/api/v1/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.username").value("angel"))
                .andExpect(jsonPath("$.rol").value("ADMIN"));
    }

    @Test
    void listarDebeRetornarOk() throws Exception {
        UsuarioService service = Mockito.mock(UsuarioService.class);
        UsuarioController controller = new UsuarioController(service);

        MockMvc mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .build();

        UsuarioResponseDTO usuario = UsuarioResponseDTO.builder()
                .id(1L)
                .username("angel")
                .rol("ADMIN")
                .build();

        Mockito.when(service.listar())
                .thenReturn(List.of(usuario));

        mockMvc.perform(get("/api/v1/usuarios"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].username").value("angel"));
    }

    @Test
    void obtenerDebeRetornarOk() throws Exception {
        UsuarioService service = Mockito.mock(UsuarioService.class);
        UsuarioController controller = new UsuarioController(service);

        MockMvc mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .build();

        UsuarioResponseDTO usuario = UsuarioResponseDTO.builder()
                .id(1L)
                .username("angel")
                .rol("ADMIN")
                .build();

        Mockito.when(service.obtener(1L))
                .thenReturn(usuario);

        mockMvc.perform(get("/api/v1/usuarios/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.username").value("angel"));
    }

    @Test
    void eliminarDebeRetornarNoContent() throws Exception {
        UsuarioService service = Mockito.mock(UsuarioService.class);
        UsuarioController controller = new UsuarioController(service);

        MockMvc mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .build();

        mockMvc.perform(delete("/api/v1/usuarios/1"))
                .andExpect(status().isNoContent());
    }
}