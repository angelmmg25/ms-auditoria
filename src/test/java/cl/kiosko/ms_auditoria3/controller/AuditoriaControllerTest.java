package cl.kiosko.ms_auditoria3.controller;

import cl.kiosko.ms_auditoria3.service.AuditoriaService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class AuditoriaControllerTest {

    @Test
    void listarDebeRetornarOk() throws Exception {

        AuditoriaService service = Mockito.mock(AuditoriaService.class);

        Mockito.when(service.listar())
                .thenReturn(List.of());

        AuditoriaController controller = new AuditoriaController(service);

        MockMvc mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .build();

        mockMvc.perform(get("/api/v1/auditorias"))
                .andExpect(status().isOk());
    }
}