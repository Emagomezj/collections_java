package main;

import stock.*;
import biblioteca.*;
import universidad.*;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== TP6: Colecciones y Sistema de Stock - Pruebas completas ===\n");

        // -------------- CASO PRÁCTICO 1: INVENTARIO ----------------
        System.out.println(">> Caso Práctico 1: Sistema de Stock\n");
        Inventario inv = new Inventario();

        // 1. Crear al menos cinco productos con diferentes categorías y agregarlos al inventario.
        Producto p1 = new Producto("P001", "Arroz 1kg", 1500.0, 50, CategoriaProducto.ALIMENTOS);
        Producto p2 = new Producto("P002", "Auriculares X200", 4500.0, 20, CategoriaProducto.ELECTRONICA);
        Producto p3 = new Producto("P003", "Remera Algodón", 1200.0, 80, CategoriaProducto.ROPA);
        Producto p4 = new Producto("P004", "Lámpara de mesa", 3200.0, 10, CategoriaProducto.HOGAR);
        Producto p5 = new Producto("P005", "Pasta dental", 800.0, 200, CategoriaProducto.ALIMENTOS);

        inv.agregarProducto(p1);
        inv.agregarProducto(p2);
        inv.agregarProducto(p3);
        inv.agregarProducto(p4);
        inv.agregarProducto(p5);

        // 2. Listar todos los productos mostrando su información y categoría.
        System.out.println("Listado completo de productos:");
        inv.listarProductos();
        System.out.println();

        // 3. Buscar un producto por ID y mostrar su información.
        System.out.println("Buscar producto por ID 'P002':");
        Producto buscado = inv.buscarProductoPorId("P002");
        if (buscado != null) buscado.mostrarInfo();
        else System.out.println("No encontrado.");
        System.out.println();

        // 4. Filtrar y mostrar productos que pertenezcan a una categoría específica.
        System.out.println("Filtrar por categoria ALIMENTOS:");
        List<Producto> alimentos = inv.filtrarPorCategoria(CategoriaProducto.ALIMENTOS);
        alimentos.forEach(Producto::mostrarInfo);
        System.out.println();

        // 5. Eliminar un producto por su ID y listar los productos restantes.
        System.out.println("Eliminar producto P004 (lampara) y listar restantes:");
        inv.eliminarProducto("P004");
        inv.listarProductos();
        System.out.println();

        // 6. Actualizar el stock de un producto existente.
        System.out.println("Actualizar stock de P003 a 100 unidades:");
        inv.actualizarStock("P003", 100);
        System.out.println("P003 ahora:");
        System.out.println(inv.buscarProductoPorId("P003"));
        System.out.println();

        // 7. Mostrar el total de stock disponible.
        System.out.println("Total de stock disponible (suma de cantidades): " + inv.obtenerTotalStock());
        System.out.println();

        // 8. Obtener y mostrar el producto con mayor stock.
        Producto mayorStock = inv.obtenerProductoConMayorStock();
        System.out.println("Producto con mayor stock:");
        if (mayorStock != null) mayorStock.mostrarInfo();
        System.out.println();

        // 9. Filtrar productos con precios entre $1000 y $3000.
        System.out.println("Filtrar productos con precio entre 1000 y 3000:");
        List<Producto> rangoPrecios = inv.filtrarProductosPorPrecio(1000, 3000);
        rangoPrecios.forEach(Producto::mostrarInfo);
        System.out.println();

        // 10. Mostrar las categorías disponibles con sus descripciones.
        System.out.println("Categorias disponibles:");
        inv.mostrarCategoriasDisponibles();
        System.out.println("\n--- Fin Caso Práctico 1 ---\n\n");

        // -------------- EJERCICIO 2: BIBLIOTECA ----------------
        System.out.println(">> Ejercicio Biblioteca (composición 1 a N):\n");
        Biblioteca biblioteca = new Biblioteca("Biblioteca Central");

        // 2. Crear al menos tres autores
        Autor a1 = new Autor("A001", "Gabriel García Márquez", "Colombia");
        Autor a2 = new Autor("A002", "Isabel Allende", "Chile");
        Autor a3 = new Autor("A003", "J.K. Rowling", "Reino Unido");

        // 3. Agregar 5 libros asociados a alguno de los Autores a la biblioteca.
        biblioteca.agregarLibro("ISBN-001", "Cien Años de Soledad", 1967, a1);
        biblioteca.agregarLibro("ISBN-002", "El Amor en los Tiempos del Cólera", 1985, a1);
        biblioteca.agregarLibro("ISBN-003", "La Casa de los Espíritus", 1982, a2);
        biblioteca.agregarLibro("ISBN-004", "Harry Potter y la Piedra Filosofal", 1997, a3);
        biblioteca.agregarLibro("ISBN-005", "Harry Potter y la Cámara Secreta", 1998, a3);

        // 4. Listar todos los libros con su información y la del autor.
        System.out.println("Listado de libros:");
        biblioteca.listarLibros();
        System.out.println();

        // 5. Buscar un libro por su ISBN y mostrar su información.
        System.out.println("Buscar libro por ISBN 'ISBN-003':");
        Libro libroBuscado = biblioteca.buscarLibroPorIsbn("ISBN-003");
        if (libroBuscado != null) libroBuscado.mostrarInfo();
        else System.out.println("No encontrado.");
        System.out.println();

        // 6. Filtrar y mostrar los libros publicados en un año específico.
        System.out.println("Filtrar libros publicados en 1997:");
        biblioteca.filtrarLibrosPorAnio(1997).forEach(Libro::mostrarInfo);
        System.out.println();

        // 7. Eliminar un libro por su ISBN y listar los libros restantes.
        System.out.println("Eliminar ISBN-002 y listar libros restantes:");
        biblioteca.eliminarLibro("ISBN-002");
        biblioteca.listarLibros();
        System.out.println();

        // 8. Mostrar la cantidad total de libros en la biblioteca.
        System.out.println("Cantidad total de libros: " + biblioteca.obtenerCantidadLibros());
        System.out.println();

        // 9. Listar todos los autores de los libros disponibles en la biblioteca.
        System.out.println("Autores disponibles en la biblioteca:");
        biblioteca.mostrarAutoresDisponibles();
        System.out.println("\n--- Fin Ejercicio Biblioteca ---\n\n");

        // -------------- EJERCICIO: UNIVERSIDAD, PROFESOR Y CURSO ----------------
        System.out.println(">> Ejercicio Universidad (bidireccional Profesor-Curso):\n");
        Universidad uni = new Universidad("Universidad Demo");

        // 1. Crear al menos 3 profesores y 5 cursos.
        Profesor prof1 = new Profesor("PR01", "Ana Pérez", "Matemáticas");
        Profesor prof2 = new Profesor("PR02", "Luis Gómez", "Programación");
        Profesor prof3 = new Profesor("PR03", "María López", "Física");

        Curso c1 = new Curso("C101", "Álgebra");
        Curso c2 = new Curso("C102", "Programación I");
        Curso c3 = new Curso("C103", "Física I");
        Curso c4 = new Curso("C104", "Estructuras de Datos");
        Curso c5 = new Curso("C105", "Cálculo");

        // 2. Agregar profesores y cursos a la universidad.
        uni.agregarProfesor(prof1);
        uni.agregarProfesor(prof2);
        uni.agregarProfesor(prof3);

        uni.agregarCurso(c1);
        uni.agregarCurso(c2);
        uni.agregarCurso(c3);
        uni.agregarCurso(c4);
        uni.agregarCurso(c5);

        // 3. Asignar profesores a cursos usando asignarProfesorACurso(...).
        uni.asignarProfesorACurso("C101", "PR01"); // Álgebra -> Ana
        uni.asignarProfesorACurso("C102", "PR02"); // Programación I -> Luis
        uni.asignarProfesorACurso("C104", "PR02"); // Estructuras de Datos -> Luis
        uni.asignarProfesorACurso("C103", "PR03"); // Física -> María

        // 4. Listar cursos con su profesor y profesores con sus cursos.
        System.out.println("Cursos con sus profesores:");
        uni.listarCursos();
        System.out.println();
        System.out.println("Profesores con sus cursos:");
        uni.listarProfesores();
        System.out.println();

        // 5. Cambiar el profesor de un curso y verificar sincronización.
        System.out.println("Reasignar C101 (Álgebra) de PR01 a PR02:");
        uni.asignarProfesorACurso("C101", "PR02");
        System.out.println("Cursos tras reasignación:");
        uni.listarCursos();
        System.out.println("Profesores tras reasignación:");
        uni.listarProfesores();
        System.out.println();

        // 6. Remover un curso y confirmar que ya no aparece en la lista del profesor.
        System.out.println("Eliminar curso C104 (Estructuras de Datos):");
        uni.eliminarCurso("C104");
        System.out.println("Cursos:");
        uni.listarCursos();
        System.out.println("Profesores:");
        uni.listarProfesores();
        System.out.println();

        // 7. Remover un profesor y dejar profesor = null en sus cursos.
        System.out.println("Eliminar profesor PR02 (Luis Gómez):");
        uni.eliminarProfesor("PR02");
        System.out.println("Profesores:");
        uni.listarProfesores();
        System.out.println("Cursos:");
        uni.listarCursos();
        System.out.println();

        // 8. Mostrar un reporte: cantidad de cursos por profesor.
        System.out.println("Reporte de cantidad de cursos por profesor:");
        uni.reporteCantidadCursosPorProfesor();
        System.out.println("\n--- Fin Ejercicio Universidad ---\n");

        System.out.println("=== FIN DE TODAS LAS PRUEBAS ===");
    }
}
