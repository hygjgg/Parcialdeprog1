public class Biblioteca {
    private String nombre;
    private Publicacion[] catalogo;
    private int cantidad;

    public Biblioteca(String nombre, int tamanio) {
        this.nombre = nombre;
        catalogo = new Publicacion[tamanio];
        cantidad = 0;
    }

    public void agregarPublicacion(Publicacion p) {
        //  BUG 1: condición incorrecta  (cantidad < catalogo.length - 1)
        //  CORREGIDO: debe permitir ocupar toda la capacidad del arreglo.
        if (cantidad < catalogo.length) {
            catalogo[cantidad] = p;
            cantidad++;
        } else {
            System.out.println("No hay espacio disponible");
        }
    }

    public void mostrarCatalogo() {
        for (int i = 0; i < cantidad; i++) {
            System.out.println(catalogo[i].mostrarDatos());
        }
    }

    public void ordenarPorAnioDesc() {
        //  BUG 2: estaba mal, comparaba con '>' pero ordenaba ascendente.
        //  CORREGIDO: usar '<' para obtener orden descendente.
        for (int i = 0; i < cantidad - 1; i++) {
            for (int j = 0; j < cantidad - i - 1; j++) {
                if (catalogo[j].getAnioPublicacion() < catalogo[j + 1].getAnioPublicacion()) {
                    Publicacion aux = catalogo[j];
                    catalogo[j] = catalogo[j + 1];
                    catalogo[j + 1] = aux;
                }
            }
        }
    }

    public Publicacion buscarPorTitulo(String titulo) {
        //  BUG 3: usaba getNombre() que no existe en Publicacion.
        //  CORREGIDO: debe usar getTitulo().
        for (int i = 0; i < cantidad; i++) {
            if (catalogo[i].getTitulo().equalsIgnoreCase(titulo)) {
                return catalogo[i];
            }
        }
        return null;
    }
}

