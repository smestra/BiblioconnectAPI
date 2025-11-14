package co.edu.unicartagena.library_api.models.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

/**
 * DTO para transferir datos de usuarios administradores.
 *
 * @author Manuel Hernández Rivas
 * @version 1.0, 2025/11/11
 */

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AdminUserDto {
    private Integer id;
    private String username;
    private String email;
    private Instant createdAt;
}
