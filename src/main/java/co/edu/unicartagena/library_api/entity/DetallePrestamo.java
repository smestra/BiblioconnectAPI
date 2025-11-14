package co.edu.unicartagena.library_api.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

/**
 * Entidad que representa un detalle de préstamo en la base de datos.
 * Contiene información sobre el préstamo, el libro asociado y el estado de devolución.
 */

@Getter
@Setter
@Entity
@Table(name = "detalle_prestamo")
public class DetallePrestamo {
    @Id
    @Column(name = "id_detalle", nullable = false)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "id_prestamo", nullable = false)
    private Prestamo idPrestamo;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_libro", nullable = false)
    private Libro idLibro;

    @Size(max = 50)
    @NotNull
    @Column(name = "estado_devolucion", nullable = false, length = 50)
    private String estadoDevolucion;

}