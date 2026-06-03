package model;

public class Periodico extends MaterialBibliografico {

    private String fechaPublicacion;
    private String nombrePeriodico;
    private String seccionPrincipal;

    public Periodico(String codigo,
                     String titulo,
                     boolean disponible,
                     boolean sePuedePrestar,
                     String fechaPublicacion,
                     String nombrePeriodico,
                     String seccionPrincipal) {

        super(codigo, titulo, disponible, sePuedePrestar);

        this.fechaPublicacion = fechaPublicacion;
        this.nombrePeriodico = nombrePeriodico;
        this.seccionPrincipal = seccionPrincipal;
    }

     @Override
    public void mostrarInformacion() {

        super.mostrarInformacion();

        System.out.println("Fecha de publicacion: " + fechaPublicacion);
        System.out.println("Nombre del periodico: " + nombrePeriodico);
        System.out.println("Seccion principal: " + seccionPrincipal);
    }
}