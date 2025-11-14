package co.edu.unicartagena.library_api.models.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * DTO para representar un libro en la API de biblioteca.
 */
@AllArgsConstructor
@Getter
@Setter
public class LibroDto {
    private Integer id;
    private String titulo;
    private String isbn;
    private EditorialDto editorial;
    private String categoria;

}
