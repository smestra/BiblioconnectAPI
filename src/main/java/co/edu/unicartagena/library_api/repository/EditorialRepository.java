package co.edu.unicartagena.library_api.repository;

import co.edu.unicartagena.library_api.entity.Editorial;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio para manejar las operaciones CRUD de la entidad Editorial.
 */
public interface EditorialRepository extends JpaRepository<Editorial, Integer> {
}
