package Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import dao.LibroDAO;
import model.Libro;

class LibroDAOTest {
	
	public LibroDAO ldao = new LibroDAO();

	@Test
	void buscarPorIdtest() {
		int id = 2;
		
		Libro libro = ldao.buscarPorId(id);
		
		assertEquals(libro.getIdLibro(), 2);				
	}
	
	
	@Test
	void buscarPorTitulotest() {
		String titulo = "La Celestina";
		
		Libro libro = ldao.buscarPorTitulo(titulo);
		
		assertEquals(libro.getTitulo(), "La Celestina");
						
	}
	
	@Test
	void obtenerTodosTest() {
		ArrayList<Libro> libro = ldao.obtenerTodos();
		
		assertNotNull(libro);
			
		assertTrue(libro.size() > 0);
						
	}
	
	@Test
	void insertarTest() {
		ArrayList<Libro> libro = ldao.obtenerTodos();
		
		int tamanyo = libro.size();
		
		Libro lib = new Libro(6, "Metafora", "Sinclair", "Misterio", 1890);
		
		boolean insertar = false;
		
		if(insertar == ldao.insertar(lib)) {
			libro = ldao.obtenerTodos();
			tamanyo = tamanyo + 1;
		}
		
		assertEquals(libro.get(tamanyo).getTitulo(), "Metafora");
		
	}

}
