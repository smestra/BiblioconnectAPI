package co.edu.unicartagena.library_api.service;

import co.edu.unicartagena.library_api.entity.AdminUser;
import co.edu.unicartagena.library_api.repository.AdminUserRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Servicio personalizado para cargar los detalles del usuario administrador desde la base de datos.
 *
 * @author Manuel Hernández Rivas
 * @version 1.0, 2025/11/11
 */

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final AdminUserRepository adminRepo;

    public CustomUserDetailsService(AdminUserRepository adminRepo) {
        this.adminRepo = adminRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AdminUser admin = adminRepo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

        if (admin instanceof UserDetails) {
            return (UserDetails) admin;
        }

        return User.withUsername(admin.getUsername())
                .password(admin.getPasswordHash())
                .authorities("ROLE_ADMIN")
                .build();
    }
}
