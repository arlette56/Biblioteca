package model;

public class Bibliotecario extends Usuario {

    private int idEmpleado;
    private String turno;

    public Bibliotecario(int idUsuario,
                         String nombre,
                         String correo,
                         String contraseña,
                         int idEmpleado,
                         String turno) {

        super(idUsuario, nombre, correo, contraseña);

        this.idEmpleado = idEmpleado;
        this.turno = turno;
    }

    public void registrarPrestamo() {
        System.out.println("Prestamo registrado.");
    }

    public void registrarDevolucion() {
        System.out.println("Devolucion registrada.");
    }

    public void consultarMateriales() {
        System.out.println("Consulta realizada.");
    }

    public void agregarMaterial() {
        System.out.println("Material agregado.");
    }

    @Override
    public void mostrarInformacion() {

        super.mostrarInformacion();

        System.out.println("ID Empleado: " + idEmpleado);
        System.out.println("Turno: " + turno);
    }
}