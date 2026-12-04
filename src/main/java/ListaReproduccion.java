public class ListaReproduccion {

    private Nodo cabeza;
    private Nodo cola;
    private Nodo actual;   // canción en reproducción
    private int tamano;

    public ListaReproduccion() {
        cabeza = null;
        cola = null;
        actual = null;
        tamano = 0;
    }

    public boolean estaVacia() {
        return cabeza == null;
    }

    // -------- INSERCIÓN ----------

    // Reproducir siguiente
    public void insertarAlInicio(Cancion c) {
        Nodo nuevo = new Nodo(c);
        nuevo.setSiguiente(cabeza);
        cabeza = nuevo;
        if (cola == null) {   // la lista estaba vacía
            cola = nuevo;
        }
        tamano++;
    }

    // Agregar a la cola
    public void insertarAlFinal(Cancion c) {
        Nodo nuevo = new Nodo(c);
        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            cola.setSiguiente(nuevo);
            cola = nuevo;
        }
        tamano++;
    }

    // Insertar entre nodos: después de la canción con ese id
    public boolean insertarDespuesDe(int idReferencia, Cancion c) {
        Nodo ref = buscarNodoPorId(idReferencia);
        if (ref == null) {
            return false;     // no existe la canción de referencia
        }
        Nodo nuevo = new Nodo(c);
        nuevo.setSiguiente(ref.getSiguiente());
        ref.setSiguiente(nuevo);
        if (ref == cola) {    // se insertó después de la cola
            cola = nuevo;
        }
        tamano++;
        return true;
    }

    public Nodo buscarNodoPorId(int id) {
        Nodo temp = cabeza;
        while (temp != null) {
            if (temp.getDato().getId() == id) {
                return temp;
            }
            temp = temp.getSiguiente();
        }
        return null;
    }

    // ---------- BÚSQUEDA ----------
    public void buscarPorTituloOArtista(String texto) {
        Nodo temp = cabeza;
        int pos = 1;
        boolean encontrada = false;
        while (temp != null) {
            Cancion c = temp.getDato();
            if (c.getTitulo().toLowerCase().contains(texto.toLowerCase())
                    || c.getArtista().toLowerCase().contains(texto.toLowerCase())) {
                System.out.println("Posición " + pos + ": " + c);
                encontrada = true;
            }
            temp = temp.getSiguiente();
            pos++;
        }
        if (!encontrada) {
            System.out.println("No se encontraron canciones.");
        }
    }

    // ---------- ELIMINACIÓN ----------
    public boolean eliminarPorId(int id) {
        return eliminarNodo(buscarNodoPorId(id));
    }

    public boolean eliminarPorTitulo(String titulo) {
        Nodo temp = cabeza;
        while (temp != null) {
            if (temp.getDato().getTitulo().equalsIgnoreCase(titulo)) {
                return eliminarNodo(temp);
            }
            temp = temp.getSiguiente();
        }
        return false;
    }

    private boolean eliminarNodo(Nodo objetivo) {
        if (estaVacia() || objetivo == null) {
            return false;                       // lista vacía o no existe
        }
        if (actual == objetivo) {
            actual = objetivo.getSiguiente();   // no perder la reproducción
        }
        if (cabeza == cola) {                   // único elemento
            cabeza = null;
            cola = null;
        } else if (objetivo == cabeza) {        // es la cabecera
            cabeza = cabeza.getSiguiente();
        } else {                                // medio o cola
            Nodo anterior = cabeza;
            while (anterior.getSiguiente() != objetivo) {
                anterior = anterior.getSiguiente();
            }
            anterior.setSiguiente(objetivo.getSiguiente());
            if (objetivo == cola) {
                cola = anterior;
            }
        }
        tamano--;
        return true;
    }

    // ---------- SIMULACIÓN ----------
    public void avanzar() {
        if (estaVacia()) {
            System.out.println("La lista está vacía.");
            return;
        }
        if (actual == null) {
            actual = cabeza;
        } else {
            actual = actual.getSiguiente();
        }
        if (actual == null) {
            System.out.println("Fin de la lista de reproducción.");
        } else {
            System.out.println("Reproduciendo: " + actual.getDato());
        }
    }

    public void mostrarDuracionTotal() {
        int total = 0;
        Nodo temp = cabeza;
        while (temp != null) {
            total += temp.getDato().getDuracionSegundos();
            temp = temp.getSiguiente();
        }
        System.out.println("Duración total: " + total / 60 + ":"
                + String.format("%02d", total % 60));
    }

    // ---------- MOSTRAR ----------
    public void mostrarLista() {
        if (estaVacia()) {
            System.out.println("La lista está vacía.");
            return;
        }
        Nodo temp = cabeza;
        int pos = 1;
        while (temp != null) {
            System.out.println(pos + ". " + temp.getDato());
            temp = temp.getSiguiente();
            pos++;
        }
    }
}
