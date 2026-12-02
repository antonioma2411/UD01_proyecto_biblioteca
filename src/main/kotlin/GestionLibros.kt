// Funciones para registrar, listar y buscar libros (Fases 4, 6 y 10).

// Pide los datos de un libro, los valida y, si todo es correcto, lo añade a la lista.
// Recibe MutableList porque la función tiene que AÑADIR un libro a la lista.
fun registrarLibro(libros: MutableList<Libro>) {
    println("--- Registrar libro ---")

    // 1) Identificador: debe ser un número entero mayor que 0
    print("Identificador del libro: ")
    val id = readln().trim().toIntOrNull()
    if (id == null || id <= 0) {
        println("Error: el identificador debe ser un número entero mayor que 0.")
        return
    }

    // 2) El identificador no puede estar repetido
    if (existeLibro(libros, id)) {
        println("Error: ya existe un libro con el identificador $id.")
        return
    }

    // 3) Título: no puede estar vacío ni ser solo espacios
    print("Título: ")
    val titulo = readln().trim()
    if (titulo.isBlank()) {
        println("Error: el título no puede estar vacío.")
        return
    }

    // 4) Autor: no puede estar vacío ni ser solo espacios
    print("Autor: ")
    val autor = readln().trim()
    if (autor.isBlank()) {
        println("Error: el autor no puede estar vacío.")
        return
    }

    // Todo correcto: se añade el libro como disponible (valor por defecto)
    val libro = Libro(id, titulo, autor)
    libros.add(libro)
    println("Libro registrado correctamente.")
}

// Devuelve true si en la lista ya hay un libro con ese identificador.
// Reutiliza buscarLibroPorId: si lo encuentra (no es null), es que existe.
fun existeLibro(libros: List<Libro>, id: Int): Boolean {
    return buscarLibroPorId(libros, id) != null
}

// Muestra todos los libros. Recibe List porque solo los LEE, no los cambia.
fun listarLibros(libros: List<Libro>) {
    println("--- Listado de libros ---")
    if (libros.isEmpty()) {
        println("No hay libros registrados.")
        return
    }

    for (libro in libros) {
        mostrarLibro(libro)
    }
}

// Busca libros cuyo título o autor contenga el texto escrito (coincidencia parcial).
// No distingue mayúsculas de minúsculas: "quijote" encuentra "El Quijote".
fun buscarLibro(libros: List<Libro>) {
    println("--- Buscar libro ---")
    print("Introduce texto a buscar: ")
    val textoBuscado = readln().trim()
    if (textoBuscado.isBlank()) {
        println("Error: el texto a buscar no puede estar vacío.")
        return
    }

    // Se cuentan los libros encontrados para saber al final si no ha salido ninguno
    var encontrados = 0
    for (libro in libros) {
        val coincideTitulo = libro.titulo.contains(textoBuscado, ignoreCase = true)
        val coincideAutor = libro.autor.contains(textoBuscado, ignoreCase = true)
        if (coincideTitulo || coincideAutor) {
            mostrarLibro(libro)
            encontrados++
        }
    }

    if (encontrados == 0) {
        println("No se han encontrado libros con ese criterio.")
    }
}

// Busca un libro por su identificador.
// Devuelve el libro encontrado o null si no hay ninguno con ese id.
fun buscarLibroPorId(libros: List<Libro>, id: Int): Libro? {
    for (libro in libros) {
        if (libro.id == id) {
            return libro
        }
    }
    return null
}

// Muestra un libro en una línea con su estado. La usan el listado y la búsqueda.
fun mostrarLibro(libro: Libro) {
    println("${libro.id} - ${libro.titulo} - ${libro.autor} - ${estadoLibro(libro)}")
}

// Devuelve el estado del libro como texto: "Disponible" o "Prestado".
fun estadoLibro(libro: Libro): String {
    if (libro.disponible) {
        return "Disponible"
    }
    return "Prestado"
}
