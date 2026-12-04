package model;
import java.util.List;
import java.util.ArrayList;

public class Historico {
    private List<Midia> reproducoes = new ArrayList<>();
    public void registrar(Midia midia) { reproducoes.add(midia); }
    public void listar() {
        if (reproducoes.isEmpty()) System.out.println("Nenhuma reproducao.");
        for (Midia m : reproducoes) System.out.println(m);
    }
    public double calcularTotalRoyalties() {
        double total = 0;
        // Ligacao dinamica: cada tipo calcula seu proprio royalty.
        for (Midia m : reproducoes) total += m.calcularRoyalty();
        return total;
    }
}