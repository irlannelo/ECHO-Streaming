package app;

import model.*;
import service.Streaming;

import java.util.Scanner;

public class Menu {
    private Streaming sistema;
    private Scanner sc = new Scanner(System.in);
    public Menu(Streaming sistema) { this.sistema = sistema; }
    private void exibirMenu() {
        System.out.println("\n========= ECHO STREAMING =========");
        System.out.println("1 - Cadastrar usuario\n2 - Cadastrar midia\n3 - Catalogo\n4 - Buscar por titulo\n5 - Criar playlist\n6 - Adicionar midia a playlist\n7 - Minhas playlists\n8 - Reproduzir midia\n9 - Historico\n10 - Alterar plano\n11 - Royalties\n12 - Remover midia do catalogo\n13 - Remover midia da playlist\n14 - Listar usuarios\n15 - Remover playlist\n16 - Remover usuario\n0 - Sair");
    }
    private String texto(String mensagem) {
        System.out.print(mensagem);
        return sc.nextLine().trim();
    }
    private int inteiro(String mensagem) {
        System.out.print(mensagem);
        while (!sc.hasNextInt()) {
            sc.nextLine();
            System.out.print("Digite um inteiro: ");
        }
        int valor = sc.nextInt();
        sc.nextLine(); // limpa o ENTER
        return valor;
    }
    private boolean plano() {
        System.out.print("Premium? (true/false): ");
        while (!sc.hasNextBoolean()) {
            sc.nextLine();
            System.out.print("Digite true ou false: ");
        }
        boolean premium = sc.nextBoolean();
        sc.nextLine();
        return premium;
    }
    private Usuario usuario() {
        Usuario u = sistema.buscarUsuario(texto("Nome do usuario: "));
        if (u == null) throw new IllegalArgumentException("Usuario nao encontrado.");
        return u;
    }
    private Midia midia() {
        Midia m = sistema.buscarMidia(texto("Titulo: "));
        if (m == null) throw new IllegalArgumentException("Midia nao encontrada.");
        return m;
    }
    private void cadastrarMidia() {
        int tipo = inteiro("1 - Musica | 2 - Podcast | 3 - Audiolivro: ");
        if (tipo < 1 || tipo > 3) throw new IllegalArgumentException("Tipo invalido.");
        String titulo = texto("Titulo: ");
        int minutos = inteiro("Duracao em minutos: ");
        Midia nova;
        switch (tipo) {
            case 1 -> nova = new Musica(titulo, minutos, texto("Artista: "));
            case 2 -> nova = new Podcast(titulo, minutos, inteiro("Episodio: "));
            default -> nova = new Audiolivro(titulo, minutos, texto("Narrador: "));
        }
        sistema.cadastrarMidia(nova);
        System.out.println("Midia cadastrada.");
    }
    public void executar() {
        int op;
        do {
            exibirMenu();
            op = inteiro("Opcao: ");
            try {
                switch (op) {
                    case 1 -> sistema.cadastrarUsuario(new Usuario(texto("Nome: "), plano()));
                    case 2 -> cadastrarMidia();
                    case 3 -> sistema.listarCatalogo();
                    case 4 -> System.out.println(midia());
                    case 5 -> usuario().criarPlaylist(texto("Nome da playlist: "));
                    case 6 -> usuario().adicionarMidia(texto("Playlist: "), midia());
                    case 7 -> usuario().listarPlaylists();
                    case 8 -> usuario().reproduzir(midia());
                    case 9 -> usuario().listarHistorico();
                    case 10 -> usuario().setPremium(plano());
                    case 11 -> sistema.relatorioRoyalties();
                    case 12 -> System.out.println(sistema.removerMidia(texto("Titulo: ")) ? "Removida." : "Nao encontrada.");
                    case 13 -> System.out.println(usuario().removerDaPlaylist(texto("Playlist: "), texto("Titulo: ")) ? "Removida." : "Nao encontrada.");
                    case 14 -> sistema.listarUsuarios();
                    case 15 -> System.out.println(usuario().removerPlaylist(texto("Playlist: ")) ? "Removida." : "Nao encontrada.");
                    case 16 -> System.out.println(sistema.removerUsuario(texto("Nome: ")) ? "Removido." : "Nao encontrado.");
                    case 0 -> System.out.println("Ate logo!");
                    default -> System.out.println("Opcao invalida.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } while (op != 0);
        sc.close();
    }
}
