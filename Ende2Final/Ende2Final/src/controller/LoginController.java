package controller;

import java.util.regex.Pattern;

import javax.swing.JOptionPane;

import dao.UsuarioDAO;
import model.Usuario;
import view.PantallaLogin;
import view.PantallaLibros;


public class LoginController {
	
    private PantallaLogin vista;
    private UsuarioDAO usuarioDAO;

    public LoginController(PantallaLogin vista) {

        this.vista = vista;
        this.usuarioDAO = new UsuarioDAO();

        eventos();
    }

    private void eventos() {

        vista.getBtnLogin().addActionListener(e -> login());
    }

    private void login() {

        String usuario = vista.getTxtUser().getText();
        String password =
                String.valueOf(vista.getTxtPass().getPassword());

        if (!Pattern.matches("^[A-Za-z0-9]{4,12}$", usuario)) {
            JOptionPane.showMessageDialog(vista, "Usuario incorrecto");
            return;
        }
     /**   if (!Pattern.matches( "^(?=.*[A-Z])(?=.*\\d).{8,}$",password)) {
            JOptionPane.showMessageDialog(vista,"Contraseña incorrecta");
            return;
        }**/
        Usuario u = usuarioDAO.login(usuario, password);

        if (u == null) {
            JOptionPane.showMessageDialog(vista,"Usuario no existe");
            return;
        }

        vista.dispose();
        
        if (u.getRol().equals("BIBLIOTECARIO")) {

            PantallaLibros pl =new PantallaLibros();
            new LibroControllerLogger(pl);
            pl.setVisible(true);

        } 
    }
}