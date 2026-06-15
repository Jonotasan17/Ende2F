package view;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class PantallaLibros extends JFrame {

    private JTable tablaLibros;

    private JButton btnAñadir;
    private JButton btnEditar;
    private JButton btnExportar;
    private JButton btnSalir;

    private JPanel panelFormulario;

    private JTextField txtTitulo;
    private JTextField txtAutor;
    private JTextField txtGenero;
    private JTextField txtAnio;

    private JButton btnGuardar;
    private JButton btnCancelar;

    public PantallaLibros() {

        setTitle("Gestión de Libros");
        setSize(900,600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // TABLA

        tablaLibros = new JTable();

        tablaLibros.setModel(new DefaultTableModel(
            new Object[] {"ID","Título","Autor","Género","Año"}, 0));

        add(new JScrollPane(tablaLibros), BorderLayout.CENTER);

        // BOTONES

        JPanel panelBotones = new JPanel();

        btnAñadir = new JButton("Añadir Libro");
        btnEditar = new JButton("Editar Libro");
        btnExportar = new JButton("Exportar Catálogo");
        btnSalir = new JButton("Salir");

        panelBotones.add(btnAñadir);
        panelBotones.add(btnEditar);
        panelBotones.add(btnExportar);
        panelBotones.add(btnSalir);

        add(panelBotones, BorderLayout.NORTH);

        // FORMULARIO

        panelFormulario = new JPanel(new GridLayout(5,2,5,5));

        txtTitulo = new JTextField();
        txtAutor = new JTextField();
        txtGenero = new JTextField();
        txtAnio = new JTextField();

        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");

        panelFormulario.add(new JLabel("Título"));
        panelFormulario.add(txtTitulo);

        panelFormulario.add(new JLabel("Autor"));
        panelFormulario.add(txtAutor);

        panelFormulario.add(new JLabel("Género"));
        panelFormulario.add(txtGenero);

        panelFormulario.add(new JLabel("Año"));
        panelFormulario.add(txtAnio);

        panelFormulario.add(btnGuardar);
        panelFormulario.add(btnCancelar);

        panelFormulario.setVisible(false);

        add(panelFormulario, BorderLayout.SOUTH);
    }

    public JTable getTablaLibros() {return tablaLibros;}
    public JButton getBtnAñadir() {return btnAñadir;}
    public JButton getBtnEditar() {return btnEditar;}
    public JButton getBtnExportar() {return btnExportar;}
    public JButton getBtnSalir() {return btnSalir;}
    public JPanel getPanelFormulario() {return panelFormulario;}
    public JTextField getTxtTitulo() {return txtTitulo;}
    public JTextField getTxtAutor() {return txtAutor;}
    public JTextField getTxtGenero() {return txtGenero;}
    public JTextField getTxtAnio() {return txtAnio;}
    public JButton getBtnGuardar() {return btnGuardar;}
    public JButton getBtnCancelar() { return btnCancelar;}
}