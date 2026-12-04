package service;

import model.Midia;
import model.Usuario;

import java.util.List;
import java.util.ArrayList;

public class Streaming {
    private List<Midia> catalogo = new ArrayList<>();
    private List<Usuario> usuarios = new ArrayList<>();
    public Midia buscarMidia(String titulo) {
        for (Midia m : catalogo) if (m.getTitulo().equalsIgnoreCase(titulo)) return m;
        return null;
    }
    public Usuario buscarUsuario(String nome) {
        for (Usuario u : usuarios) if (u.getNome().equalsIgnoreCase(nome)) return u;
        return null;
    }
    public void cadastrarMidia(Midia midia) {
        if (buscarMidia(midia.getTitulo()) != null) throw new IllegalArgumentException("Titulo ja cadastrado.");
        catalogo.add(midia);
    }
    public void cadastrarUsuario(Usuario usuario) {
        if (buscarUsuario(usuario.getNome()) != null) throw new IllegalArgumentException("Usuario ja cadastrado.");
        usuarios.add(usuario);
    }
    public void listarCatalogo() {
        if (catalogo.isEmpty()) System.out.println("Catalogo vazio.");
        for (Midia m : catalogo) System.out.println(m);
    }
    public void listarUsuarios() {
        if (usuarios.isEmpty()) System.out.println("Nenhum usuario.");
        for (Usuario u : usuarios) System.out.println(u);
    }
    public boolean removerMidia(String titulo) {
        Midia m = buscarMidia(titulo);
        if (m == null) return false;
        // Remove das playlists, mas preserva o historico de reproducoes.
        for (Usuario u : usuarios) u.removerDosVinculos(titulo);
        return catalogo.remove(m);
    }
    public boolean removerUsuario(String nome) {
        Usuario u = buscarUsuario(nome);
        return u != null && usuarios.remove(u);
    }
    public void relatorioRoyalties() {
        double total = 0;
        for (Usuario u : usuarios) {
            double valor = u.calcularRoyalties();
            System.out.printf("%s: R$ %.3f%n", u.getNome(), valor);
            total += valor;
        }
        System.out.printf("Total: R$ %.3f%n", total);
    }
}
