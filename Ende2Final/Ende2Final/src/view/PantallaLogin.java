package view;

import javax.swing.*;
import java.awt.*;

public class PantallaLogin extends JFrame {

    private JTextField txtUser;
    private JPasswordField txtPass;
    private JButton btnLogin;

    public PantallaLogin() {

        setTitle("Login - Biblioteca");
        setSize(350, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        initUI();
    }

    private void initUI() {

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 1, 10, 10));

        // ================= USER =================
        JPanel userPanel = new JPanel(new BorderLayout());
        userPanel.add(new JLabel("Usuario:"), BorderLayout.NORTH);
        txtUser = new JTextField();
        userPanel.add(txtUser, BorderLayout.CENTER);

        // ================= PASSWORD =================
        JPanel passPanel = new JPanel(new BorderLayout());
        passPanel.add(new JLabel("Contraseña:"), BorderLayout.NORTH);
        txtPass = new JPasswordField();
        passPanel.add(txtPass, BorderLayout.CENTER);

        // ================= BUTTON =================
        btnLogin = new JButton("Iniciar sesión");

        // ================= ADD =================
        panel.add(userPanel);
        panel.add(passPanel);
        panel.add(new JLabel()); // espacio
        panel.add(btnLogin);

        add(panel);
    }

    // ================= GETTERS =================
    public JTextField getTxtUser() {return txtUser;}
    public JPasswordField getTxtPass() {return txtPass;}
    public JButton getBtnLogin() {return btnLogin;}
}