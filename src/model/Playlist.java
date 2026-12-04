package model;

import java.util.List;
import java.util.ArrayList;

public class Playlist {
    private String nome;
    private List<Midia> midias = new ArrayList<>();
    public Playlist(String nome) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome invalido.");
        this.nome = nome.trim();
    }
    public String getNome() { return nome; }
    public int getQuantidade() { return midias.size(); }
    public Midia buscarMidia(String titulo) {
        for (Midia m : midias) if (m.getTitulo().equalsIgnoreCase(titulo)) return m;
        return null;
    }
    // Agregacao: recebe uma midia que ja existe no catalogo.
    public void adicionarMidia(Midia midia, boolean premium) {
        if (midia == null) throw new IllegalArgumentException("Midia inexistente.");
        if (buscarMidia(midia.getTitulo()) != null) throw new IllegalArgumentException("Midia ja adicionada.");
        if (!premium && midias.size() >= 10) throw new IllegalArgumentException("Limite de 10 midias atingido.");
        midias.add(midia);
    }
    public boolean removerMidia(String titulo) {
        Midia encontrada = buscarMidia(titulo);
        return encontrada != null && midias.remove(encontrada);
    }
    public void listarMidias() {
        System.out.println("Playlist: " + nome + " (" + midias.size() + " midias)");
        for (Midia m : midias) System.out.println(m);
    }
}
