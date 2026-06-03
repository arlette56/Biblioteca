package model;

public class Prestamo {

    private int idPrestamo;
    private String fechaPrestamo;
    private String fechaDevolucion;
    private String estado;

    private Alumno alumno;
    private MaterialBibliografico material;

    public Prestamo(int idPrestamo,
                    String fechaPrestamo,
                    String fechaDevolucion,
                    String estado,
                    Alumno alumno,
                    MaterialBibliografico material) {

        this.idPrestamo = idPrestamo;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;
        this.estado = estado;
        this.alumno = alumno;
        this.material = material;
    }

    public void registrarPrestamo() {
        System.out.println("Prestamo registrado.");
    }

    public void registrarDevolucion() {
        System.out.println("Devolucion registrada.");
    }

    public void mostrarInformacion() {

    System.out.println("ID Prestamo: " + idPrestamo);
    System.out.println("Fecha Prestamo: " + fechaPrestamo);
    System.out.println("Fecha Devolucion: " + fechaDevolucion);
    System.out.println("Estado: " + estado);

    System.out.println("\n--- Alumno ---");
    alumno.mostrarInformacion();

    System.out.println("\n--- Material ---");
    material.mostrarInformacion();
    }
}