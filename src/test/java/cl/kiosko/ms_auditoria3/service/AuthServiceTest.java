package cl.kiosko.ms_auditoria3.service;

import cl.kiosko.ms_auditoria3.DTO.AuthResponseDTO;
import cl.kiosko.ms_auditoria3.DTO.LoginRequestDTO;
import cl.kiosko.ms_auditoria3.DTO.UsuarioRequestDTO;
import cl.kiosko.ms_auditoria3.exception.DuplicateResourceException;
import cl.kiosko.ms_auditoria3.exception.InvalidCredentialsException;
import cl.kiosko.ms_auditoria3.model.Usuario;
import cl.kiosko.ms_auditoria3.repository.UsuarioRepository;
import cl.kiosko.ms_auditoria3.security.JwtService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class AuthServiceTest {

    @Test
    void registerDebeGuardarUsuarioCuandoUsernameNoExiste() {

        UsuarioRepository repository = Mockito.mock(UsuarioRepository.class);
        JwtService jwtService = Mockito.mock(JwtService.class);
        PasswordEncoder passwordEncoder = Mockito.mock(PasswordEncoder.class);

        AuthService service = new AuthService(repository, jwtService, passwordEncoder);

        UsuarioRequestDTO request = new UsuarioRequestDTO();
        request.setUsername("angel");
        request.setPassword("1234");
        request.setRol("ADMIN");

        Mockito.when(repository.existsByUsername("angel"))
                .thenReturn(false);

        Mockito.when(passwordEncoder.encode("1234"))
                .thenReturn("password-encriptada");

        service.register(request);

        Mockito.verify(repository).save(Mockito.any(Usuario.class));
    }

    @Test
    void registerDebeLanzarExcepcionCuandoUsernameYaExiste() {

        UsuarioRepository repository = Mockito.mock(UsuarioRepository.class);
        JwtService jwtService = Mockito.mock(JwtService.class);
        PasswordEncoder passwordEncoder = Mockito.mock(PasswordEncoder.class);

        AuthService service = new AuthService(repository, jwtService, passwordEncoder);

        UsuarioRequestDTO request = new UsuarioRequestDTO();
        request.setUsername("angel");
        request.setPassword("1234");
        request.setRol("ADMIN");

        Mockito.when(repository.existsByUsername("angel"))
                .thenReturn(true);

        assertThrows(DuplicateResourceException.class, () -> service.register(request));

        Mockito.verify(repository, Mockito.never()).save(Mockito.any(Usuario.class));
    }

    @Test
    void loginDebeRetornarTokenCuandoCredencialesSonValidas() {

        UsuarioRepository repository = Mockito.mock(UsuarioRepository.class);
        JwtService jwtService = Mockito.mock(JwtService.class);
        PasswordEncoder passwordEncoder = Mockito.mock(PasswordEncoder.class);

        AuthService service = new AuthService(repository, jwtService, passwordEncoder);

        LoginRequestDTO request = new LoginRequestDTO();
        request.setUsername("angel");
        request.setPassword("1234");

        Usuario usuario = Usuario.builder()
                .id(1L)
                .username("angel")
                .password("password-encriptada")
                .rol("ADMIN")
                .build();

        Mockito.when(repository.findByUsername("angel"))
                .thenReturn(Optional.of(usuario));

        Mockito.when(passwordEncoder.matches("1234", "password-encriptada"))
                .thenReturn(true);

        Mockito.when(jwtService.generarToken("angel", "ADMIN"))
                .thenReturn("token-prueba");

        AuthResponseDTO response = service.login(request);

        assertNotNull(response);
        assertEquals("token-prueba", response.getToken());
        assertEquals("Bearer", response.getTipo());
    }

    @Test
    void loginDebeLanzarExcepcionCuandoUsuarioNoExiste() {

        UsuarioRepository repository = Mockito.mock(UsuarioRepository.class);
        JwtService jwtService = Mockito.mock(JwtService.class);
        PasswordEncoder passwordEncoder = Mockito.mock(PasswordEncoder.class);

        AuthService service = new AuthService(repository, jwtService, passwordEncoder);

        LoginRequestDTO request = new LoginRequestDTO();
        request.setUsername("angel");
        request.setPassword("1234");

        Mockito.when(repository.findByUsername("angel"))
                .thenReturn(Optional.empty());

        assertThrows(InvalidCredentialsException.class, () -> service.login(request));
    }

    @Test
    void loginDebeLanzarExcepcionCuandoPasswordEsIncorrecta() {

        UsuarioRepository repository = Mockito.mock(UsuarioRepository.class);
        JwtService jwtService = Mockito.mock(JwtService.class);
        PasswordEncoder passwordEncoder = Mockito.mock(PasswordEncoder.class);

        AuthService service = new AuthService(repository, jwtService, passwordEncoder);

        LoginRequestDTO request = new LoginRequestDTO();
        request.setUsername("angel");
        request.setPassword("mala");

        Usuario usuario = Usuario.builder()
                .id(1L)
                .username("angel")
                .password("password-encriptada")
                .rol("ADMIN")
                .build();

        Mockito.when(repository.findByUsername("angel"))
                .thenReturn(Optional.of(usuario));

        Mockito.when(passwordEncoder.matches("mala", "password-encriptada"))
                .thenReturn(false);

        assertThrows(InvalidCredentialsException.class, () -> service.login(request));
    }
}