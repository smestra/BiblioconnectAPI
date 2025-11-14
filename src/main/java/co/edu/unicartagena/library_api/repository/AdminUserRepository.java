package co.edu.unicartagena.library_api.repository;

import co.edu.unicartagena.library_api.entity.AdminUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repositorio para la entidad AdminUser.
 * Permite realizar operaciones CRUD y consultas personalizadas en la tabla de usuarios administradores.
 *
 * @author Manuel Hernández Rivas
 * @version 1.0, 2025/11/11
 */
public interface AdminUserRepository extends JpaRepository<AdminUser, Integer> {
    Optional<AdminUser> findByUsername(String username);
}
