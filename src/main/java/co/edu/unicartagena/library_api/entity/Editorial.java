package co.edu.unicartagena.library_api.entity;

import co.edu.unicartagena.library_api.models.dto.EditorialDto;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

/**
 * Entidad que representa una editorial en la base de datos.
 * Contiene información sobre la editorial, incluyendo su nombre, dirección, teléfono y email.
 * También establece una relación con la entidad Libro.
 */

@Getter
@Setter
@Entity
@Table(name = "editorial")
public class Editorial {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_editorial", nullable = false)
    private Integer id;

    @Size(max = 100)
    @NotNull
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Size(max = 200)
    @Column(name = "direccion", length = 200)
    private String direccion;

    @Size(max = 20)
    @Column(name = "telefono", length = 20)
    private String telefono;

    @Size(max = 100)
    @Column(name = "email", length = 100)
    private String email;

    public EditorialDto toDto() {
        EditorialDto editorialDto = new EditorialDto();
        editorialDto.setNombre(this.nombre);
        editorialDto.setDireccion(this.direccion);
        editorialDto.setTelefono(this.telefono);
        editorialDto.setEmail(this.email);
        return editorialDto;
    }

}