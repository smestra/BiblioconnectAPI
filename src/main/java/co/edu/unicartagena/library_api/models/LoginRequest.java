package co.edu.unicartagena.library_api.models;

import lombok.Getter;
import lombok.Setter;

/**
 * Modelo para manejar las solicitudes de inicio de sesión.
 *
 * @author Manuel Hernández Rivas
 * @version 1.0, 2025/11/11
 */
@Getter
@Setter
public class LoginRequest {
    private String username;
    private String password;
}
