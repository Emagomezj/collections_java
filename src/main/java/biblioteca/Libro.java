package biblioteca;

public class Libro {
    private String isbn;
    private String titulo;
    private int anioPublicacion;
    private Autor autor;

    public Libro(String isbn, String titulo, int anioPublicacion, Autor autor) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.anioPublicacion = anioPublicacion;
        this.autor = autor;
    }

    public String getIsbn() { return isbn; }
    public String getTitulo() { return titulo; }
    public int getAnioPublicacion() { return anioPublicacion; }
    public Autor getAutor() { return autor; }

    public void mostrarInfo() {
        System.out.printf("Libro[ISBN=%s, Titulo=%s, Anio=%d]\n  Autor: %s\n",
                isbn, titulo, anioPublicacion, autor);
    }

    @Override
    public String toString() {
        return String.format("Libro[isbn=%s, titulo=%s, anio=%d, autor=%s]",
                isbn, titulo, anioPublicacion, autor.getNombre());
    }
}

