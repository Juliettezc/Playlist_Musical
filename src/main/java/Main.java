import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static ListaReproduccion lista = new ListaReproduccion();

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Elige una opción: ");
            switch (opcion) {
                case 1 -> lista.insertarAlInicio(pedirCancion());
                case 2 -> lista.insertarAlFinal(pedirCancion());
                case 3 -> insertarDespues();
                case 4 -> {
                    System.out.print("Título o artista a buscar: ");
                    lista.buscarPorTituloOArtista(sc.nextLine());
                }
                case 5 -> eliminar();
                case 6 -> lista.avanzar();
                case 7 -> lista.mostrarDuracionTotal();
                case 8 -> lista.mostrarLista();
                case 0 -> System.out.println("¡Fin del Programa!");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    static void mostrarMenu() {
        System.out.println("\n===== PLAYLIST MUSICAL =====");
        System.out.println("1. Reproducir siguiente (insertar al inicio)");
        System.out.println("2. Agregar a la cola (insertar al final)");
        System.out.println("3. Insertar después de una canción");
        System.out.println("4. Buscar por título o artista");
        System.out.println("5. Eliminar canción");
        System.out.println("6. Avanzar a la siguiente canción");
        System.out.println("7. Ver duración total");
        System.out.println("8. Mostrar lista");
        System.out.println("0. Salir");
    }

    static Cancion pedirCancion() {
        int id;
        while (true) {
            id = leerEntero("Id: ");
            if (lista.buscarNodoPorId(id) == null) break;
            System.out.println("Ese id ya existe, usa otro.");
        }
        System.out.print("Título: ");
        String titulo = sc.nextLine();
        System.out.print("Artista: ");
        String artista = sc.nextLine();
        int duracion = leerEntero("Duración en segundos: ");
        return new Cancion(id, titulo, artista, duracion);
    }

    static void insertarDespues() {
        int idRef = leerEntero("Id de la canción de referencia: ");
        if (lista.buscarNodoPorId(idRef) == null) {
            System.out.println("No existe esa canción.");
            return;
        }
        lista.insertarDespuesDe(idRef, pedirCancion());
    }

    static void eliminar() {
        System.out.print("Eliminar por (1) id o (2) título: ");
        int tipo = leerEntero("");
        boolean ok;
        if (tipo == 1) {
            ok = lista.eliminarPorId(leerEntero("Id: "));
        } else {
            System.out.print("Título: ");
            ok = lista.eliminarPorTitulo(sc.nextLine());
        }
        System.out.println(ok ? "Canción eliminada." : "No se pudo eliminar (lista vacía o no existe).");
    }

    static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Escribe un número válido.");
            }
        }
    }
}
