package co.edu.unicartagena.library_api.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * Entidad que representa un tipo de usuario en la base de datos.
 * Contiene información sobre el nombre del tipo de usuario, los días de préstamo permitidos,
 * el número máximo de libros que puede prestar y la multa por día de retraso.
 */

@Getter
@Setter
@Entity
@Table(name = "tipo_usuarios")
public class TipoUsuario {
    @Id
    @Column(name = "id_tipo_usuario", nullable = false)
    private Integer id;

    @Size(max = 100)
    @NotNull
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @NotNull
    @Column(name = "dias_prestamos", nullable = false)
    private Integer diasPrestamos;

    @NotNull
    @Column(name = "max_libros", nullable = false)
    private Integer maxLibros;

    @NotNull
    @Column(name = "multa_dias", nullable = false, precision = 10, scale = 2)
    private BigDecimal multaDias;

}