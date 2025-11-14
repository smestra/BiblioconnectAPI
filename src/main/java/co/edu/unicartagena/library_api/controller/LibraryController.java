package co.edu.unicartagena.library_api.controller;

import co.edu.unicartagena.library_api.entity.Editorial;
import co.edu.unicartagena.library_api.entity.Genero;
import co.edu.unicartagena.library_api.entity.Libro;
import co.edu.unicartagena.library_api.models.CreateLibroRequest;
import co.edu.unicartagena.library_api.models.dto.LibroDto;
import co.edu.unicartagena.library_api.service.LibraryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para manejar las operaciones de la API de biblioteca.
 */

@RestController
@RequestMapping(path = "/api/v1/library")
public class LibraryController {

    private final LibraryService libraryService;

    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @GetMapping("/books")
    public List<LibroDto> getAllBooks() {
        return libraryService.findAll();
    }

    @GetMapping("/books/{bookId}")
    public LibroDto getBookById(@PathVariable int bookId) {
        return libraryService.findById(bookId);
    }

    @PostMapping("/books")
    public Libro createBook(@RequestBody CreateLibroRequest request) {
        return libraryService.crearLibro(request);
    }

    @DeleteMapping("/books/{bookId}")
    public void deleteBook(@PathVariable Integer bookId) {
        libraryService.eliminarLibro(bookId);
    }

    @PutMapping("/books/{bookId}")
    public Libro updateBook(@PathVariable Integer bookId, @RequestBody CreateLibroRequest request) {
        return libraryService.actualizarLibro(bookId, request);
    }
    // NUEVOS ENDPOINTS
    @GetMapping("/editorials")
    public List<Editorial> getAllEditorials() {
        return libraryService.obtenerTodasLasEditoriales();
    }

    @GetMapping("/genres")
    public List<Genero> getAllGenres() {
        return libraryService.obtenerTodosLosGeneros();
    }



}
