package co.edu.unicartagena.library_api.repository;

import co.edu.unicartagena.library_api.entity.Genero;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio para manejar las operaciones CRUD de la entidad Genero.
 */
public interface CategoriaRepository extends JpaRepository<Genero, Integer> {
}
