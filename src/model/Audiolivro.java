package model;

import model.Midia;

public class Audiolivro extends Midia {
    private String narrador;
    public Audiolivro(String titulo, int minutos, String narrador) {
        super(titulo, minutos);
        if (narrador == null || narrador.isBlank()) throw new IllegalArgumentException("Narrador invalido.");
        this.narrador = narrador;
    }
    public String getNarrador() { return narrador; }
    @Override
    public double calcularRoyalty() { return getMinutos() * 0.03; }
    @Override
    public String toString() { return "[AUDIOLIVRO] " + super.toString() + " | Narrador: " + narrador; }
}
