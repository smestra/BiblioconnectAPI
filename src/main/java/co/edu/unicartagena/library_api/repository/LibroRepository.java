package co.edu.unicartagena.library_api.repository;

import co.edu.unicartagena.library_api.entity.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio para la entidad Libro.
 * Proporciona métodos para realizar operaciones CRUD sobre los libros en la base de datos.
 */
@Repository
public interface LibroRepository extends JpaRepository<Libro, Integer> {


}
