package cl.kiosko.ms_auditoria3.security;

import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;

class JwtServiceTest {

    @Test
    void generarTokenDebePermitirExtraerUsernameYRol() {

        JwtService jwtService = new JwtService();

        ReflectionTestUtils.setField(
                jwtService,
                "secretKey",
                "MiClaveSuperSecretaParaJwt123456"
        );

        ReflectionTestUtils.setField(
                jwtService,
                "expirationTime",
                86400000L
        );

        String token = jwtService.generarToken("angel", "ADMIN");

        assertNotNull(token);
        assertEquals("angel", jwtService.extraerUsername(token));
        assertEquals("ADMIN", jwtService.extraerRol(token));
    }

    @Test
    void tokenValidoDebeRetornarTrueCuandoTokenCoincideConUsername() {

        JwtService jwtService = new JwtService();

        ReflectionTestUtils.setField(
                jwtService,
                "secretKey",
                "MiClaveSuperSecretaParaJwt123456"
        );

        ReflectionTestUtils.setField(
                jwtService,
                "expirationTime",
                86400000L
        );

        String token = jwtService.generarToken("angel", "ADMIN");

        assertTrue(jwtService.tokenValido(token, "angel"));
    }

    @Test
    void tokenValidoDebeRetornarFalseCuandoUsernameNoCoincide() {

        JwtService jwtService = new JwtService();

        ReflectionTestUtils.setField(
                jwtService,
                "secretKey",
                "MiClaveSuperSecretaParaJwt123456"
        );

        ReflectionTestUtils.setField(
                jwtService,
                "expirationTime",
                86400000L
        );

        String token = jwtService.generarToken("angel", "ADMIN");

        assertFalse(jwtService.tokenValido(token, "otroUsuario"));
    }
}