package co.edu.unicartagena.library_api.service;

import co.edu.unicartagena.library_api.entity.AdminUser;
import co.edu.unicartagena.library_api.models.LoginRequest;
import co.edu.unicartagena.library_api.models.RegistrationRequest;
import co.edu.unicartagena.library_api.models.dto.AdminUserDto;
import co.edu.unicartagena.library_api.repository.AdminUserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;

/**
 * Servicio para manejar la autenticación y el registro de usuarios administradores.
 *
 * @author Manuel Hernández Rivas
 * @version 1.0, 2025/11/11
 */

@Service
public class AuthService {
    private final AdminUserRepository adminUserRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public AuthService(AdminUserRepository adminUserRepository, BCryptPasswordEncoder passwordEncoder) {
        this.adminUserRepository = adminUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public AdminUserDto authenticate(LoginRequest request) {
        AdminUser admin = adminUserRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new IllegalArgumentException("Credenciales inválidas"));

        boolean matches = passwordEncoder.matches(request.getPassword(), admin.getPasswordHash());
        if (!matches) {
            throw new IllegalArgumentException("Credenciales inválidas");
        }

        return new AdminUserDto(
                admin.getId(),
                admin.getUsername(),
                admin.getEmail(),
                admin.getCreatedAt()
        );
    }

    public AdminUserDto register(RegistrationRequest req) {
        if (adminUserRepository.findByUsername(req.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Username ya existe");
        }

        AdminUser admin = new AdminUser();
        admin.setUsername(req.getUsername());
        admin.setPasswordHash(passwordEncoder.encode(req.getPassword()));
        admin.setEmail(req.getEmail());
        admin.setCreatedAt(Instant.now());

        AdminUser saved = adminUserRepository.save(admin);

        return new AdminUserDto(saved.getId(), saved.getUsername(), saved.getEmail(), saved.getCreatedAt());
    }
}
