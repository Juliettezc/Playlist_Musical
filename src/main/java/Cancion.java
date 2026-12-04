public class Cancion {

    private int id;
    private String titulo;
    private String artista;
    private int duracionSegundos;

    public Cancion(int id, String titulo, String artista, int duracionSegundos) {
        this.id = id;
        this.titulo = titulo;
        this.artista = artista;
        this.duracionSegundos = duracionSegundos;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getArtista() { return artista; }
    public int getDuracionSegundos() { return duracionSegundos; }

    public String getDuracionFormateada() {
        return String.format("%d:%02d", duracionSegundos / 60, duracionSegundos % 60);
    }

    @Override
    public String toString() {
        return "[" + id + "] " + titulo + " - " + artista
                + " (" + getDuracionFormateada() + ")";
    }
}
