package co.edu.unicartagena.library_api.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Modelo para manejar las solicitudes de registro de nuevos usuarios.
 *
 * @author Manuel Hernández Rivas
 * @version 1.0, 2025/11/11
 */

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RegistrationRequest {
    private String username;
    private String password;
    private String email;
}
