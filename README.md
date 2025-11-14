# API Principal - Lógica de Negocio | Proyecto: BiblioConnect

Este repositorio contiene el código fuente de la API encargada de la **lógica de negocio central** del Sistema de Gestión Bibliotecaria **BiblioConnect**.

Aquí se implementan y exponen los endpoints para las **operaciones principales** del sistema, incluyendo:

- Gestión completa de libros (CRUD).

Este servicio actúa como el *core* funcional al que interactúan las interfaces de usuario (web, móvil, etc.) para las operaciones diarias de la biblioteca.



# Documentación de la API de Biblioteca

Base URL: _/api/v1/library_

## Operaciones

<hr>

1. ### Obtener todos los libros.

Endpoint: GET **/books**

Descripción: Devuelve una lista de todos los libros disponibles en la biblioteca.
- Request: No requiere parámetros.

- Response:

```json
[
  {
    "titulo": "Fundamentos de Física",
    "isbn": "978-3-16-148410-0",
    "editorial": {
      "nombre": "Alfa Editorial",
      "direccion": "Av. Central 100",
      "telefono": "555-2222",
      "email": "contacto@alfa.com"
    },
    "categoria": "Ciencia"
  },
  {
    "titulo": "Cien años de soledad",
    "isbn": "978-84-376-0494-7",
    "editorial": {
      "nombre": "Beta Libros",
      "direccion": "Carrera 45 #20-15",
      "telefono": "555-3333",
      "email": "info@beta.com"
    },
    "categoria": "Literatura"
  },
  {
    "titulo": "Historia del Mundo",
    "isbn": "978-0-12-345678-9",
    "editorial": {
      "nombre": "Alfa Editorial",
      "direccion": "Av. Central 100",
      "telefono": "555-2222",
      "email": "contacto@alfa.com"
    },
    "categoria": "Historia"
  },
  {
    "titulo": "Metro 2034",
    "isbn": "12345",
    "editorial": {
      "nombre": "Beta Libros",
      "direccion": "Carrera 45 #20-15",
      "telefono": "555-3333",
      "email": "info@beta.com"
    },
    "categoria": "Literatura"
  }
]
```

<hr>

### 2. Obtener un libro por ID

Endpoint: GET **/books/{bookId}**

Descripción: Devuelve la información de un libro específico.

- Request:
**Path Parameter:** bookId (entero, requerido) - ID del libro.
- Response:

```json
{
  "titulo": "Fundamentos de Física",
  "isbn": "978-3-16-148410-0",
  "editorial": {
    "nombre": "Alfa Editorial",
    "direccion": "Av. Central 100",
    "telefono": "555-2222",
    "email": "contacto@alfa.com"
  },
  "categoria": "Ciencia"
}
```

<hr>

### 3. Crear un nuevo libro

Endpoint: POST **/books**

Descripción: Crea un nuevo libro en la biblioteca.

- Request:
Body:
```json
{
  "titulo":"Metro 2033",
  "isbn":"12345",
  "idEditorial":"2",
  "idCategoria":"2"
}
```
Response:
```json
{
  "id": 5,
  "titulo": "Metro 2033",
  "isbn": "12345",
  "estado": "1",
  "idEditorial": {
    "id": 2,
    "nombre": "Beta Libros",
    "direccion": "Carrera 45 #20-15",
    "telefono": "555-3333",
    "email": "info@beta.com"
  },
  "idCategoria": {
    "id": 2,
    "nombre": "Literatura",
    "descripcion": "Novelas, cuentos y poesía"
  }
}
```

<hr>

### 4. Actualizar un libro

Endpoint: PUT **/books/{bookId}**

Descripción: Actualiza la información de un libro existente.

Request:

- Path Parameter: bookId (entero, requerido) - ID del libro.
- Body:
```json
{
  "titulo":"Metro 2034",
  "isbn":"12345",
  "idEditorial":"2",
  "idCategoria":"2"
}
```

Response:
```json
{
  "id": 5,
  "titulo": "Metro 2034",
  "isbn": "12345",
  "estado": "1",
  "idEditorial": {
    "id": 2,
    "nombre": "Beta Libros",
    "direccion": "Carrera 45 #20-15",
    "telefono": "555-3333",
    "email": "info@beta.com"
  },
  "idCategoria": {
    "id": 2,
    "nombre": "Literatura",
    "descripcion": "Novelas, cuentos y poesía"
  }
}
```

<hr>

### 5. Eliminar un libro

Endpoint: DELETE **/books/{bookId}**

Descripción: Elimina un libro de la biblioteca.

Request:
**Path Parameter:** bookId (entero, requerido) - ID del libro.

Response: No retorna contenido (1 si se elimino).

<hr></hr>
Maneras de consumir la API
Herramientas como Postman o cURL:


Ejemplo con cURL para obtener todos los libros:
curl -X GET http://localhost:8080/api/v1/library/books
