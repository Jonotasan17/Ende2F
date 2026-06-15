package dao;

import java.sql.*;
import java.util.ArrayList;

import model.Libro;

public class LibroDAO {

    public ArrayList<Libro> obtenerTodos() {

        ArrayList<Libro> libros = new ArrayList<>();

        String sql = "SELECT * FROM libros";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Libro libro = new Libro();

                libro.setIdLibro(rs.getInt("idLibro"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setAutor(rs.getString("autor"));
                libro.setGenero(rs.getString("genero"));
                libro.setAnioPublicacion(rs.getInt("anioPublicacion"));

                libros.add(libro);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return libros;
    }
    public Libro buscarPorId(int id) {

        String sql =
                "SELECT * FROM libros WHERE idLibro=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Libro libro = new Libro();

                libro.setIdLibro(rs.getInt("idLibro"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setAutor(rs.getString("autor"));
                libro.setGenero(rs.getString("genero"));
                libro.setAnioPublicacion(rs.getInt("anioPublicacion"));

                return libro;
 
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
    
    public Libro buscarPorTitulo(String titulo) {

        Libro libro = null;

        String sql = "SELECT * FROM libros WHERE titulo = ?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, titulo);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                libro = new Libro();

                libro.setIdLibro(rs.getInt("idLibro"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setAutor(rs.getString("autor"));
                libro.setGenero(rs.getString("genero"));
                libro.setAnioPublicacion(rs.getInt("anioPublicacion"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return libro;
    }
    
    public boolean insertar(Libro libro) {

        String sql = "INSERT INTO libros (titulo,autor,genero,anioPublicacion) VALUES(?,?,?,?)";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getAutor());
            ps.setString(3, libro.getGenero());
            ps.setInt(4, libro.getAnioPublicacion());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public boolean actualizar(Libro libro) {

        String sql = "UPDATE libros SET titulo=?, autor=?, genero=?, anioPublicacion=? WHERE idLibro=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getAutor());
            ps.setString(3, libro.getGenero());
            ps.setInt(4, libro.getAnioPublicacion());
            ps.setInt(5, libro.getIdLibro());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

}