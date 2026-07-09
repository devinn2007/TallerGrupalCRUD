package modelo;

public class Estudiante {
    
    // Atributos del estudiante, son privados para que no los cambien directamente
    // Usamos Integer para el ID para que pueda ser nulo antes de guardarlo en la base
    private Integer id; 
    private String cedula;
    private String nombres;
    private String apellidos;
    private String correo;
    private String carrera;
    private int semestre;

    // Constructor vacío por si necesitamos crear un estudiante sin datos todavía
    public Estudiante() {
    }

    // Constructor para cuando guardamos un estudiante nuevo
    // (No le pasamos ID porque SQLite se lo pone solito)
    public Estudiante(String cedula, String nombres, String apellidos, String correo, String carrera, int semestre) {
        this.cedula = cedula;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.correo = correo;
        this.carrera = carrera;
        this.semestre = semestre;
    }

    // Constructor para cuando leemos de la base de datos
    // (Aquí sí va el ID porque ya lo sacamos de la tabla)
    public Estudiante(Integer id, String cedula, String nombres, String apellidos, String correo, String carrera, int semestre) {
        this.id = id;
        this.cedula = cedula;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.correo = correo;
        this.carrera = carrera;
        this.semestre = semestre;
    }

    // Getters y Setters para poder ver y cambiar los datos del estudiante

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public int getSemestre() {
        return semestre;
    }

    public void setSemestre(int semestre) {
        this.semestre = semestre;
    }
    

    // Este método lo usamos para imprimir el estudiante con el formato solicitado
    @Override
    public String toString() {
        return "ID: " + id + 
               "\nNombre: " + nombres + " " + apellidos + 
               "\nCorreo: " + correo + 
               "\nCarrera: " + carrera + 
               "\nSemestre: " + semestre + "\n";
    }
}