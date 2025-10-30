public class Usuario implements IGestionPrestamos {
    private String nombre;
    private Publicacion[] prestamos;
    private int cantidadActual;
    private int cantidadMaxPrestamos;

    public Usuario(String nombre, int cantidadMaxPrestamos) {
        this.nombre = nombre;
        this.cantidadMaxPrestamos = cantidadMaxPrestamos;
        prestamos = new Publicacion[cantidadMaxPrestamos];
        cantidadActual = 0;
    }

    @Override
    public void agregarPrestamo(Publicacion p) {
        if (cantidadActual < cantidadMaxPrestamos) {
            prestamos[cantidadActual] = p;
            cantidadActual++;
        } else {
            System.out.println("Límite de préstamos alcanzado");
        }
    }

    @Override
    public void mostrarPrestamos() {
        System.out.println("Préstamos de " + nombre + ":");
        for (int i = 0; i < cantidadActual; i++) {
            Publicacion p = prestamos[i];
            String tipo = "";
            if (p instanceof Libro) {
                tipo = ((Libro)p).tipoPrestamo();
            } else if (p instanceof Revista) {
                tipo = ((Revista)p).tipoPrestamo();
            }
            System.out.println(p.mostrarDatos() + " -- " + tipo);
        }
    }
}
