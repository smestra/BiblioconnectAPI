package co.edu.unicartagena.library_api.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

/**
 * Entidad que representa un libro en la base de datos.
 * Contiene información sobre el título, ISBN, estado, editorial y categoría del libro.
 */

@Getter
@Setter
@Entity
@Table(name = "libro")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_libro", nullable = false)
    private Integer id;

    @Size(max = 200)
    @NotNull
    @Column(name = "titulo", nullable = false, length = 200)
    private String titulo;

    @Size(max = 50)
    @NotNull
    @Column(name = "isbn", nullable = false, length = 50)
    private String isbn;

    @NotNull
    @Lob
    @Column(name = "estado", nullable = false)
    private String estado;


    @NotNull
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "id_editorial", nullable = false)
    private Editorial idEditorial;

    @NotNull
    @ManyToOne(fetch = FetchType.EAGER, optional = false)
    @JoinColumn(name = "id_genero", nullable = false)
    private Genero idGenero;

}