package co.edu.unicartagena.library_api.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Modelo de solicitud para crear un libro en la API de biblioteca.
 * Este modelo contiene los campos necesarios para crear un libro, incluyendo el título, ISBN,
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class CreateLibroRequest {

    private String titulo;
    private String isbn;
    private Integer idEditorial;
    private Integer idCategoria;

}
