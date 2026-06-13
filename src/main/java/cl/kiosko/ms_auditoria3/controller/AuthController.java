package cl.kiosko.ms_auditoria3.controller;

import cl.kiosko.ms_auditoria3.DTO.AuthResponseDTO;
import cl.kiosko.ms_auditoria3.DTO.LoginRequestDTO;
import cl.kiosko.ms_auditoria3.DTO.UsuarioRequestDTO;
import cl.kiosko.ms_auditoria3.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(
            @Valid @RequestBody UsuarioRequestDTO request) {

        service.register(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Usuario registrado correctamente");
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(
            @Valid @RequestBody LoginRequestDTO request) {

        return ResponseEntity.ok(service.login(request));
    }
}