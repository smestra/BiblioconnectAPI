package co.edu.unicartagena.library_api.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.Hibernate;

import java.io.Serializable;
import java.util.Objects;

/**
 * Clase que representa la clave primaria compuesta para la entidad LibroAutor.
 * Contiene los identificadores de libro y autor.
 */

@Getter
@Setter
@Embeddable
public class LibroAutorId implements Serializable {
    private static final long serialVersionUID = 4967880929344978869L;
    @NotNull
    @Column(name = "id_libro", nullable = false)
    private Integer idLibro;

    @NotNull
    @Column(name = "id_autor", nullable = false)
    private Integer idAutor;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        LibroAutorId entity = (LibroAutorId) o;
        return Objects.equals(this.idLibro, entity.idLibro) &&
                Objects.equals(this.idAutor, entity.idAutor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idLibro, idAutor);
    }

}