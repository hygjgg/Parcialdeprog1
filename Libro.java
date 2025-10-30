public class Libro extends Publicacion {
    private String autor;

    public Libro(String titulo, int anioPublicacion, String autor) {
        super(titulo, anioPublicacion);
        this.autor = autor;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    @Override
    public String mostrarDatos() {
        return "Libro: " + getTitulo() + " – Autor: " + autor + " – Año: " + getAnioPublicacion();
    }

    public String tipoPrestamo() {
        return "Préstamo por 15 días";
    }
}
