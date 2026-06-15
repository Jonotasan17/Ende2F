package view;

import controller.LoginController;
import view.PantallaLogin;

public class Main {

    public static void main(String[] args) {

    	PantallaLogin vista = new PantallaLogin();

        new LoginController(vista);
        
        vista.setVisible(true);
    }
}