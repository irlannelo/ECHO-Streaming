package app;

import service.Streaming;

public class Main {
    public static void main(String[] args) {
        Streaming sistema = new Streaming();
        Menu menu = new Menu(sistema);
        menu.executar();
    }
}
