package dao;

import java.util.List;
import modelo.Estudiante;

// Interfaz con los métodos obligatorios para hacer el CRUD
public interface IEstudianteDAO {
    void crearTabla();
    void guardar(Estudiante estudiante);
    List<Estudiante> listar();
    Estudiante buscarPorId(int id);
    void actualizar(Estudiante estudiante);
    void eliminar(int id);
}