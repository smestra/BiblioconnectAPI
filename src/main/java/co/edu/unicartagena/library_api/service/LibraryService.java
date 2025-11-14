package co.edu.unicartagena.library_api.service;

import co.edu.unicartagena.library_api.entity.Editorial;
import co.edu.unicartagena.library_api.entity.Genero;
import co.edu.unicartagena.library_api.entity.Libro;
import co.edu.unicartagena.library_api.models.CreateLibroRequest;
import co.edu.unicartagena.library_api.models.dto.LibroDto;
import co.edu.unicartagena.library_api.repository.CategoriaRepository;
import co.edu.unicartagena.library_api.repository.EditorialRepository;
import co.edu.unicartagena.library_api.repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

import static co.edu.unicartagena.library_api.constans.Constants.ESTADO_ACTIVO;

/**
 * Servicio para manejar las operaciones de la API de biblioteca.
 */
@Service
public class LibraryService {
    private final LibroRepository libroRepository;
    private final EditorialRepository editorialRepository;
    private final CategoriaRepository categoriaRepository;

    public LibraryService(LibroRepository libroRepository,
                          EditorialRepository editorialRepository,
                          CategoriaRepository categoriaRepository) {

        this.libroRepository = libroRepository;
        this.editorialRepository = editorialRepository;
        this.categoriaRepository = categoriaRepository;
    }


    /**
     * Busca todos los libros en la base de datos y los retorna como una lista de objetos LibroDto.
     * @return Lista de objetos LibroDto que representan todos los libros en la base de datos.
     */
    public List<LibroDto> findAll() {
        List<Libro> libros = libroRepository.findAll();
        return libros.stream()
                 .filter(libro -> ESTADO_ACTIVO.equals(libro.getEstado()))

                .map(libro -> new LibroDto(
                        libro.getId(),
                        libro.getTitulo(),
                        libro.getIsbn(),
                        libro.getIdEditorial().toDto(),
                        libro.getIdGenero().getNombre()))
                .toList();
    }

    /**
     * Busca un libro en estado activo por su ID y lo retorna como un objeto LibroDto.
     *
     * @param idLibro ID del libro a buscar.
     * @return Objeto LibroDto que representa el libro encontrado.
     */
    public LibroDto findById(Integer idLibro) {
        Libro libro = libroRepository.findById(idLibro)
                .orElseThrow(() -> new IllegalArgumentException("Libro no encontrado con ID: " + idLibro));

        if (!ESTADO_ACTIVO.equals(libro.getEstado())) {
            throw new IllegalArgumentException("El libro con ID " + idLibro + " no está activo.");
        }

        return new LibroDto(
                libro.getId(),
                libro.getTitulo(),
                libro.getIsbn(),
                libro.getIdEditorial().toDto(),
                libro.getIdGenero().getNombre());
    }

    public List<Editorial> obtenerTodasLasEditoriales() {
        return editorialRepository.findAll();
    }

    /**
     * Obtiene todos los géneros/categorías
     */
    public List<Genero> obtenerTodosLosGeneros() {
        return categoriaRepository.findAll();
    }
    /**
     * Crea un nuevo libro en la base de datos.
     *
     */
    public Libro crearLibro(CreateLibroRequest libro) {
        Libro nuevoLibro = new Libro();
        nuevoLibro.setTitulo(libro.getTitulo());
        nuevoLibro.setIsbn(libro.getIsbn());
        nuevoLibro.setEstado(ESTADO_ACTIVO);

        Editorial editorial = editorialRepository.findById(libro.getIdEditorial())
                .orElseThrow(() -> new IllegalArgumentException("Editorial no encontrada con ID: " + libro.getIdEditorial()));

        nuevoLibro.setIdEditorial(editorial);
        nuevoLibro.setIdGenero(categoriaRepository.findById(libro.getIdCategoria())
                .orElseThrow(() -> new IllegalArgumentException("Categoría no encontrada con ID: " + libro.getIdCategoria())));

        return libroRepository.save(nuevoLibro);
    }

    /**
     * Eliminar un libro por id
     */
    public void eliminarLibro(Integer idLibro) {
    if (!libroRepository.existsById(idLibro)) {
        throw new IllegalArgumentException("Libro no encontrado con ID: " + idLibro);
    }
        libroRepository.deleteById(idLibro);
    }

    /**
     * Actualiza un libro existente en la base de datos.
     *
     * @param idLibro ID del libro a actualizar.
     * @param libro   Objeto CreateLibroRequest que contiene los nuevos datos del libro.
     * @return El libro actualizado.
     */
    public Libro actualizarLibro(Integer idLibro, CreateLibroRequest libro) {
        Libro libroExistente = libroRepository.findById(idLibro)
                .orElseThrow(() -> new IllegalArgumentException("Libro no encontrado con ID: " + idLibro));

        libroExistente.setTitulo(libro.getTitulo());
        libroExistente.setIsbn(libro.getIsbn());
        libroExistente.setEstado(ESTADO_ACTIVO);


        libroExistente.setIdEditorial(editorialRepository.findById(libro.getIdEditorial())
                .orElseThrow(() -> new IllegalArgumentException("Editorial no encontrada con ID: " + libro.getIdEditorial())));

        libroExistente.setIdGenero(categoriaRepository.findById(libro.getIdCategoria())
                .orElseThrow(() -> new IllegalArgumentException("Categoría no encontrada con ID: " + libro.getIdCategoria())));
        return libroRepository.save(libroExistente);
    }


}
