package model;

public class Alumno extends Usuario {

    private int matricula;
    private String carrera;
    private int cuatrimestre;
    private String correoInstitucional;

    public Alumno(int idUsuario,
                  String nombre,
                  String correo,
                  String contraseña,
                  int matricula,
                  String carrera,
                  int cuatrimestre,
                  String correoInstitucional) {

        super(idUsuario, nombre, correo, contraseña);

        this.matricula = matricula;
        this.carrera = carrera;
        this.cuatrimestre = cuatrimestre;
        this.correoInstitucional = correoInstitucional;
    }

    public void verPrestamosActivos() {
        System.out.println("Mostrando prestamos activos.");
    }

    public boolean validarLimitePrestamo() {
        return true;
    }

    @Override
    public void mostrarInformacion() {

        super.mostrarInformacion();

        System.out.println("Matricula: " + matricula);
        System.out.println("Carrera: " + carrera);
        System.out.println("Cuatrimestre: " + cuatrimestre);
        System.out.println("Correo institucional: " + correoInstitucional);
    }
}