package dao;

import conexion.ConexionSQLite;
import modelo.Estudiante;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// Aquí hacemos que funcionen los métodos de la interfaz
public class EstudianteDAOImpl implements IEstudianteDAO {
    
    private final ConexionSQLite conexionDB;

    public EstudianteDAOImpl() {
        this.conexionDB = new ConexionSQLite();
    }

    @Override
    public void crearTabla() {
        // Código SQL para crear la tabla
        String sql = "CREATE TABLE IF NOT EXISTS estudiante(" +
                     "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                     "cedula TEXT NOT NULL," +
                     "nombres TEXT NOT NULL," +
                     "apellidos TEXT NOT NULL," +
                     "correo TEXT," +
                     "carrera TEXT," +
                     "semestre INTEGER)";
        
        try (Connection conn = conexionDB.conectar();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Error al crear la tabla: " + e.getMessage());
        }
    }

    @Override
    public void guardar(Estudiante e) {
        // Usamos los ? para meter los datos después y evitar problemas
        String sql = "INSERT INTO estudiante(cedula, nombres, apellidos, correo, carrera, semestre) VALUES(?,?,?,?,?,?)";
        
        try (Connection conn = conexionDB.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            // Pasamos los datos del estudiante a los ? del SQL
            pstmt.setString(1, e.getCedula());
            pstmt.setString(2, e.getNombres());
            pstmt.setString(3, e.getApellidos());
            pstmt.setString(4, e.getCorreo());
            pstmt.setString(5, e.getCarrera());
            pstmt.setInt(6, e.getSemestre());
            
            pstmt.executeUpdate();
            System.out.println("¡Estudiante guardado!");
        } catch (SQLException ex) {
            System.out.println("Error al guardar: " + ex.getMessage());
        }
    }

    @Override
    public List<Estudiante> listar() {
        List<Estudiante> estudiantes = new ArrayList<>(); 
        String sql = "SELECT * FROM estudiante";
        
        try (Connection conn = conexionDB.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) { 
            
            // Mientras haya filas en la tabla, armamos el estudiante y lo metemos a la lista
            while (rs.next()) {
                estudiantes.add(new Estudiante(
                        rs.getInt("id"), rs.getString("cedula"), rs.getString("nombres"),
                        rs.getString("apellidos"), rs.getString("correo"),
                        rs.getString("carrera"), rs.getInt("semestre")
                ));
            }
        } catch (SQLException ex) {
            System.out.println("Error al mostrar la lista: " + ex.getMessage());
        }
        return estudiantes;
    }

    @Override
    public Estudiante buscarPorId(int id) {
        String sql = "SELECT * FROM estudiante WHERE id = ?";
        try (Connection conn = conexionDB.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id); // Le pasamos el ID que queremos buscar
            ResultSet rs = pstmt.executeQuery();
            
            // Si lo encuentra, armamos el objeto Estudiante y lo devolvemos
            if (rs.next()) {
                return new Estudiante(
                        rs.getInt("id"), rs.getString("cedula"), rs.getString("nombres"),
                        rs.getString("apellidos"), rs.getString("correo"),
                        rs.getString("carrera"), rs.getInt("semestre")
                );
            }
        } catch (SQLException ex) {
            System.out.println("Error al buscar: " + ex.getMessage());
        }
        return null; // Si no hay nadie con ese ID, devolvemos null
    }

    @Override
    public void actualizar(Estudiante e) {
        String sql = "UPDATE estudiante SET cedula=?, nombres=?, apellidos=?, correo=?, carrera=?, semestre=? WHERE id=?";
        try (Connection conn = conexionDB.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            // Volvemos a meter los datos editados en los ?
            pstmt.setString(1, e.getCedula());
            pstmt.setString(2, e.getNombres());
            pstmt.setString(3, e.getApellidos());
            pstmt.setString(4, e.getCorreo());
            pstmt.setString(5, e.getCarrera());
            pstmt.setInt(6, e.getSemestre());
            pstmt.setInt(7, e.getId()); // El último ? es el ID para saber a quién actualizar
            
            pstmt.executeUpdate();
            System.out.println("¡Estudiante actualizado!");
        } catch (SQLException ex) {
            System.out.println("Error al editar: " + ex.getMessage());
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM estudiante WHERE id = ?";
        try (Connection conn = conexionDB.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id); // Le decimos qué ID borrar
            pstmt.executeUpdate();
            System.out.println("¡Estudiante eliminado!");
        } catch (SQLException ex) {
            System.out.println("Error al borrar: " + ex.getMessage());
        }
    }
}
