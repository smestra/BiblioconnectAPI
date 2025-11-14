package co.edu.unicartagena.library_api.models.dto;

import lombok.Getter;
import lombok.Setter;

/**
 * DTO para representar una editorial en la API de biblioteca.
 */
@Getter
@Setter
public class EditorialDto {

    private String nombre;
    private String direccion;
    private String telefono;
    private String email;

}
