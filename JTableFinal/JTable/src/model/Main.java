package model;

import java.awt.EventQueue;

import controller.CadastroController;
import view.CadastroView;

public class Main {

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    CadastroView view = new CadastroView();
                    AnimalRepositorio repositorio = new AnimalRepositorio();
                    new CadastroController(view, repositorio);
                    view.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
