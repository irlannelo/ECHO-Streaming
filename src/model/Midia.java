package model;

public class Midia {
    private String titulo;
    private int minutos;

    public Midia(String titulo, int minutos) {
        if (titulo == null || titulo.isBlank() || minutos <= 0)
            throw new IllegalArgumentException("Titulo ou duracao invalida.");
        setTitulo(titulo);
        setMinutos(minutos);
    }
    public String getTitulo() { return titulo; }
    public int getMinutos() { return minutos; }
    public void setTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) throw new IllegalArgumentException("Titulo invalido.");
        this.titulo = titulo.trim();
    }
    public void setMinutos(int minutos) {
        if (minutos <= 0) throw new IllegalArgumentException("Duracao invalida.");
        this.minutos = minutos;
    }
    public double calcularRoyalty() { return 0; }
    @Override
    public String toString() { return titulo + " | " + minutos + " min"; }
}
