package controller;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.logging.*;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import dao.LibroDAO;
import model.Libro;
import view.PantallaLibros;
import util.LibroFilter;

public class LibroControllerLogger {

    private PantallaLibros vista;
    private LibroDAO dao;
    private int idSeleccionado = -1;
    /*
     * Crear un Logger asociado a esta clase.
     */
    public static Logger logger = Logger.getLogger(LibroControllerLogger.class.getName());
    
    
    public LibroControllerLogger(PantallaLibros vista) {

        this.vista = vista;
        dao = new LibroDAO();

        /*
         * Configurar el logger al arrancar la aplicación.
         */
        try {
        	logger.setUseParentHandlers(false);
        	
        	FileHandler filehandler = new FileHandler("biblioteca.log", true);
        	filehandler.setFormatter(new SimpleFormatter());
        	logger.addHandler(filehandler);
        	
        	logger.setFilter(new LibroFilter());
        	
        	logger.setLevel(Level.INFO);
        	filehandler.setLevel(Level.ALL);
        		
        	
        }catch (Exception e) {
			logger.severe("Error al cargar el filehandler");
		}
        
        cargarTabla();
        eventos();
    }
    /*
     * Crear un FileHandler para que los mensajes se almacenen
     * en un fichero llamado biblioteca.log
     */

    private void eventos() {

        vista.getBtnAñadir().addActionListener(e -> nuevo());
        vista.getBtnEditar().addActionListener(e -> editar());
        vista.getBtnGuardar().addActionListener(e -> guardar());
        vista.getBtnCancelar().addActionListener( e -> vista.getPanelFormulario().setVisible(false));
        vista.getBtnExportar().addActionListener(e -> exportar());
        vista.getBtnSalir() .addActionListener( e -> System.exit(0));
    }

    private void cargarTabla() {
    	logger.info("Cargar Tabla");
        DefaultTableModel modelo =(DefaultTableModel)vista.getTablaLibros() .getModel();
        modelo.setRowCount(0);

        for (Libro l : dao.obtenerTodos()) {

            modelo.addRow(new Object[] {
                    l.getIdLibro(),
                    l.getTitulo(),
                    l.getAutor(),
                    l.getGenero(),
                    l.getAnioPublicacion()
            });
            
            logger.info("Carga de tabla de libros");
        }
    }

    private void nuevo() {

        idSeleccionado = -1;

        vista.getTxtTitulo().setText("");
        vista.getTxtAutor().setText("");
        vista.getTxtGenero().setText("");
        vista.getTxtAnio().setText("");

        vista.getPanelFormulario().setVisible(true);
        logger.info("Panel de insercion visible");
    }

    private void editar() {

        int fila =vista.getTablaLibros().getSelectedRow();
        
        if (fila == -1) return;

        idSeleccionado =(int) vista.getTablaLibros().getValueAt(fila, 0);

        vista.getTxtTitulo().setText(vista.getTablaLibros().getValueAt(fila, 1).toString());
        vista.getTxtAutor().setText(vista.getTablaLibros() .getValueAt(fila, 2).toString());
        vista.getTxtGenero().setText(vista.getTablaLibros().getValueAt(fila, 3).toString());
        vista.getTxtAnio().setText(vista.getTablaLibros().getValueAt(fila, 4).toString());
        vista.getPanelFormulario().setVisible(true);
    }

    private void guardar() {

        try {
        	 // ================= VALIDACIÓN AÑO (4 cifras) =================
            if (!vista.getTxtAnio().getText().matches("^\\d{4}$")) {
                JOptionPane.showMessageDialog(vista,
                        "El año de publicación no es correcto (debe tener 4 cifras)");
                return;
            }
            
            Libro libro = new Libro();

            libro.setTitulo(vista.getTxtTitulo().getText());
            libro.setAutor(vista.getTxtAutor().getText());
            libro.setGenero( vista.getTxtGenero().getText());
            libro.setAnioPublicacion(Integer.parseInt(vista.getTxtAnio().getText()));

            boolean correcto;

            if (idSeleccionado == -1) {

                correcto = dao.insertar(libro);
                logger.info("GUARDA Nuevo Libro insertado");

            } else {

                libro.setIdLibro(idSeleccionado);
                correcto = dao.actualizar(libro);
                logger.info("GUARDA Libro seleccionado ha sido actualizado");
            }

            if (correcto) {
                cargarTabla();
                vista.getPanelFormulario().setVisible(false);
                logger.info("Tabla actualizada");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(vista,"Datos incorrectos");
            logger.warning("Datos introducidos incorrectos");
        }
    }

    private void exportar() {

        try {

            ArrayList<Libro> libros = dao.obtenerTodos();

            ObjectOutputStream oos =new ObjectOutputStream(new FileOutputStream("catalogo.dat"));

            oos.writeObject(libros);
            oos.close();

            JOptionPane.showMessageDialog(vista,"Exportado correctamente");
            logger.info("Datos exportados correctamente");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(vista, "Error exportando");
        }
    }
}