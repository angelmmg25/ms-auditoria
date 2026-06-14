package cl.kiosko.ms_auditoria3.controller;

import cl.kiosko.ms_auditoria3.DTO.AuthResponseDTO;
import cl.kiosko.ms_auditoria3.DTO.LoginRequestDTO;
import cl.kiosko.ms_auditoria3.DTO.UsuarioRequestDTO;
import cl.kiosko.ms_auditoria3.service.AuthService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class AuthControllerTest {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void registerDebeRetornarCreated() throws Exception {
        AuthService service = Mockito.mock(AuthService.class);
        AuthController controller = new AuthController(service);

        MockMvc mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .build();

        UsuarioRequestDTO request = new UsuarioRequestDTO();
        request.setUsername("angel");
        request.setPassword("1234");
        request.setRol("ADMIN");

        mockMvc.perform(post("/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(content().string("Usuario registrado correctamente"));
    }

    @Test
    void loginDebeRetornarOkConToken() throws Exception {
        AuthService service = Mockito.mock(AuthService.class);
        AuthController controller = new AuthController(service);

        MockMvc mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .build();

        LoginRequestDTO request = new LoginRequestDTO();
        request.setUsername("angel");
        request.setPassword("1234");

        AuthResponseDTO response = AuthResponseDTO.builder()
                .token("token-prueba")
                .tipo("Bearer")
                .build();

        Mockito.when(service.login(Mockito.any(LoginRequestDTO.class)))
                .thenReturn(response);

        mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").value("token-prueba"))
                .andExpect(jsonPath("$.tipo").value("Bearer"));
    }
}