package model;
import java.util.List;
import java.util.ArrayList;

public class Usuario {
    private String nome;
    private boolean premium;
    private List<Playlist> playlists = new ArrayList<>();
    // Composicao: cada usuario cria e possui seu historico.
    private Historico historico = new Historico();
    public Usuario(String nome, boolean premium) {
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("Nome invalido.");
        this.nome = nome.trim();
        this.premium = premium;
    }
    public Usuario(String nome) { this(nome, false); }
    public String getNome() { return nome; }
    public boolean isPremium() { return premium; }
    public void setPremium(boolean premium) {
        if (!premium) {
            for (Playlist p : playlists)
                if (p.getQuantidade() > 10) throw new IllegalArgumentException("Reduza as playlists para 10 midias antes de mudar o plano.");
        }
        this.premium = premium;
    }
    public Playlist buscarPlaylist(String nome) {
        for (Playlist p : playlists) if (p.getNome().equalsIgnoreCase(nome)) return p;
        return null;
    }
    public void criarPlaylist(String nome) {
        if (buscarPlaylist(nome) != null) throw new IllegalArgumentException("Playlist ja existe.");
        playlists.add(new Playlist(nome));
    }
    public void adicionarMidia(String playlist, Midia midia) {
        Playlist p = buscarPlaylist(playlist);
        if (p == null) throw new IllegalArgumentException("Playlist nao encontrada.");
        p.adicionarMidia(midia, premium);
    }
    public boolean removerDaPlaylist(String playlist, String titulo) {
        Playlist p = buscarPlaylist(playlist);
        return p != null && p.removerMidia(titulo);
    }
    public boolean removerPlaylist(String nome) {
        Playlist p = buscarPlaylist(nome);
        return p != null && playlists.remove(p);
    }
    public void removerDosVinculos(String titulo) {
        for (Playlist p : playlists) p.removerMidia(titulo);
    }
    public void listarPlaylists() {
        if (playlists.isEmpty()) System.out.println("Nenhuma playlist.");
        for (Playlist p : playlists) p.listarMidias();
    }
    public void reproduzir(Midia midia) {
        if (midia == null) throw new IllegalArgumentException("Midia nao encontrada.");
        historico.registrar(midia);
        System.out.printf("Reproduzindo: %s%nRoyalty: R$ %.3f%n", midia.getTitulo(), midia.calcularRoyalty());
    }
    public void listarHistorico() { historico.listar(); }
    public double calcularRoyalties() { return historico.calcularTotalRoyalties(); }
    @Override
    public String toString() { return nome + " | " + (premium ? "Premium" : "Gratis"); }
}