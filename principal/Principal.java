package principal;

import dao.EstudianteDAOImpl;
import dao.IEstudianteDAO;
import modelo.Estudiante;
import java.util.List;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        // Usamos Scanner para leer lo que escribe el usuario en consola
        Scanner scanner = new Scanner(System.in);
        
        // Creamos el DAO para poder usar los métodos de la base de datos
        IEstudianteDAO dao = new EstudianteDAOImpl(); 
        
        // Nos aseguramos de crear la tabla antes de que el usuario haga algo
        dao.crearTabla(); 

        int opcion = 0;
        
        // Ciclo para que el menú siga apareciendo hasta que elijan salir (6)
        do {
            System.out.println("\n========= SISTEMA =========");
            System.out.println("1. Registrar estudiante");
            System.out.println("2. Listar estudiantes");
            System.out.println("3. Buscar estudiante");
            System.out.println("4. Actualizar estudiante");
            System.out.println("5. Eliminar estudiante");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opcion: ");
            
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiamos el salto de línea para que no se buguee el scanner

            switch (opcion) {
                case 1:
                    // REGISTRAR: Pedimos datos por teclado
                    System.out.print("Cedula: "); String ced = scanner.nextLine();
                    System.out.print("Nombres: "); String nom = scanner.nextLine();
                    System.out.print("Apellidos: "); String ape = scanner.nextLine();
                    System.out.print("Correo: "); String cor = scanner.nextLine();
                    System.out.print("Carrera: "); String car = scanner.nextLine();
                    System.out.print("Semestre: "); int sem = scanner.nextInt();
                    
                    // Armamos el objeto con lo que escribió el usuario y lo guardamos
                    Estudiante nuevo = new Estudiante(ced, nom, ape, cor, car, sem);
                    dao.guardar(nuevo);
                    break;
                    
                case 2:
                    // LISTAR: Traemos la lista de la BD y la mostramos
                    List<Estudiante> lista = dao.listar();
                    System.out.println("\n--- Lista de Estudiantes ---");
                    for (Estudiante e : lista) {
                        System.out.println(e.toString());
                    }
                    break;
                    
                case 3:
                    // BUSCAR: Pedimos el ID y mostramos el resultado
                    System.out.print("Ingrese ID del estudiante a buscar: ");
                    int idBuscar = scanner.nextInt();
                    Estudiante encontrado = dao.buscarPorId(idBuscar);
                    
                    if (encontrado != null) {
                        System.out.println("\n" + encontrado.toString());
                    } else {
                        System.out.println("No se encontro ese estudiante.");
                    }
                    break;
                    
                case 4:
                    // ACTUALIZAR: Primero buscamos al estudiante
                    System.out.print("Ingrese ID del estudiante a actualizar: ");
                    int idAct = scanner.nextInt();
                    scanner.nextLine(); // limpiamos buffer
                    Estudiante estAct = dao.buscarPorId(idAct);
                    
                    // Si existe, le cambiamos los datos
                    if (estAct != null) {
                        System.out.print("Nuevos Nombres (actual: " + estAct.getNombres() + "): ");
                        estAct.setNombres(scanner.nextLine());
                        
                        System.out.print("Nuevos Apellidos (actual: " + estAct.getApellidos() + "): ");
                        estAct.setApellidos(scanner.nextLine());
                        
                        System.out.print("Nueva Carrera (actual: " + estAct.getCarrera() + "): ");
                        estAct.setCarrera(scanner.nextLine());
                        
                        System.out.print("Nuevo Semestre (actual: " + estAct.getSemestre() + "): ");
                        estAct.setSemestre(scanner.nextInt());
                        
                        // Mandamos a guardar los cambios en la BD
                        dao.actualizar(estAct);
                    } else {
                        System.out.println("No se encontro ese estudiante.");
                    }
                    break;
                    
                case 5:
                    // ELIMINAR: Pedimos el ID y ejecutamos el borrado
                    System.out.print("Ingrese ID del estudiante a eliminar: ");
                    int idEliminar = scanner.nextInt();
                    dao.eliminar(idEliminar);
                    break;
                    
                case 6:
                    System.out.println("Saliendo...");
                    break;
                    
                default:
                    System.out.println("Opcion incorrecta.");
            }
        } while (opcion != 6);
        
        scanner.close(); // Cerramos el scanner al terminar
    }
}