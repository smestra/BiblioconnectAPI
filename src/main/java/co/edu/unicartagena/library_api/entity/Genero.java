package co.edu.unicartagena.library_api.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

/**
 * Entidad que representa una categoría en la base de datos.
 * Contiene información sobre la categoría, incluyendo su nombre y descripción.
 */

@Getter
@Setter
@Entity
@Table(name = "genero")
public class Genero {
    @Id
    @Column(name = "id_genero", nullable = false)
    private Integer id;

    @Size(max = 100)
    @NotNull
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Lob
    @Column(name = "descripcion")
    private String descripcion;

}