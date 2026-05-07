package main;

import vista.ClienteView;
import controlador.ClienteController;

public class Main {
    public static void main(String[] args) {

        ClienteView view = new ClienteView();
        new ClienteController(view);

        view.setVisible(true);
    }
}