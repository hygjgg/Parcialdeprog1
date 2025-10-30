public class Main {
    public static void main(String[] args) {

        Biblioteca biblio = new Biblioteca("Biblioteca Central", 5);

        biblio.agregarPublicacion(new Libro("El Quijote", 1605, "Cervantes"));
        biblio.agregarPublicacion(new Revista("Ciencia Hoy", 2023, 58));
        biblio.agregarPublicacion(new Libro("Java para Todos", 2020, "J. López"));
        biblio.agregarPublicacion(new Revista("Tecnología y Sociedad", 2024, 12));

        System.out.println(" Catálogo original: ");
        biblio.mostrarCatalogo();

        System.out.println(" Catálogo ordenado: ");
        biblio.ordenarPorAnioDesc();
        biblio.mostrarCatalogo();

        System.out.println(" Búsqueda por título: ");
        Publicacion encontrada = biblio.buscarPorTitulo("Ciencia Hoy");
        if (encontrada != null) {
            System.out.println("Encontrada: " + encontrada.mostrarDatos());
        } else {
            System.out.println("No se encontró la publicación.");
        }

        IGestionPrestamos usuario = new Usuario("María", 3);
        usuario.agregarPrestamo(new Libro("El Quijote", 1605, "Cervantes"));
        usuario.agregarPrestamo(new Revista("Ciencia Hoy", 2023, 58));

        System.out.println(" Préstamos registrados:");
        usuario.mostrarPrestamos();
    }
}
