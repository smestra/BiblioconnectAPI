package co.edu.unicartagena.library_api.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

/**
 * Entidad que representa la relación entre un libro y un autor en la base de datos.
 * Contiene información sobre el tipo de contribución del autor al libro.
 * Establece relaciones con las entidades Libro y Autor.
 */

@Getter
@Setter
@Entity
@Table(name = "libro_autor")
public class LibroAutor {
    @EmbeddedId
    private LibroAutorId id;

    @MapsId("idLibro")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "id_libro", nullable = false)
    private Libro idLibro;

    @MapsId("idAutor")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "id_autor", nullable = false)
    private Autor idAutor;

    @Size(max = 100)
    @NotNull
    @Column(name = "tipo_contribucion", nullable = false, length = 100)
    private String tipoContribucion;

}