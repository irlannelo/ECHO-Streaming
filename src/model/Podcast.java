package model;

public class Podcast extends Midia {
    private int episodio;
    public Podcast(String titulo, int minutos, int episodio) {
        super(titulo, minutos);
        setEpisodio(episodio);
    }
    public int getEpisodio() { return episodio; }
    public void setEpisodio(int episodio) {
        if (episodio < 1) throw new IllegalArgumentException("Episodio invalido.");
        this.episodio = episodio;
    }
    @Override
    public double calcularRoyalty() { return getMinutos() * 0.02; }
    @Override
    public String toString() { return "[PODCAST] " + super.toString() + " | Episodio: " + episodio; }
}

