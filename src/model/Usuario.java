package model;

public class Usuario {

    protected int idUsuario;
    protected String nombre;
    protected String correo;
    protected String contraseña;

    public Usuario(int idUsuario,
                   String nombre,
                   String correo,
                   String contraseña) {

        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.correo = correo;
        this.contraseña = contraseña;
    }

    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
    }
}