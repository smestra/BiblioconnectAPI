package co.edu.unicartagena.library_api.controller;

import co.edu.unicartagena.library_api.config.JwtUtil;
import co.edu.unicartagena.library_api.models.LoginRequest;
import co.edu.unicartagena.library_api.models.RegistrationRequest;
import co.edu.unicartagena.library_api.models.dto.AdminUserDto;
import co.edu.unicartagena.library_api.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Controlador para manejar las operaciones de autenticación y registro de usuarios administradores.
 *
 * @author Manuel Hernández Rivas
 * @version 1.0, 2025/11/11
 */


@RestController
@RequestMapping(path = "/api/v1/auth")
public class AuthController {
    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;
    private final AuthService authService;

    public AuthController(AuthenticationManager authManager, JwtUtil jwtUtil, AuthService authService) {
        this.authManager = authManager;
        this.jwtUtil = jwtUtil;
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword()));
        String token = jwtUtil.generateToken(req.getUsername());
        return ResponseEntity.ok(Map.of("token", token));
    }

    @PostMapping("/register")
    public ResponseEntity<AdminUserDto> register(@RequestBody RegistrationRequest request) {
        try {
            AdminUserDto dto = authService.register(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(dto);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
    }
}
