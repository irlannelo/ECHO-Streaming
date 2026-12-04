package model;

public class Musica extends Midia {
    private String artista;
    public Musica(String titulo, int minutos, String artista) {
        super(titulo, minutos);
        if (artista == null || artista.isBlank()) throw new IllegalArgumentException("Artista invalido.");
        this.artista = artista;
    }
    public String getArtista() { return artista; }
    @Override
    public double calcularRoyalty() { return 0.005; }
    @Override
    public String toString() { return "[MUSICA] " + super.toString() + " | Artista: " + artista; }
}
