package model;

public class Revista extends MaterialBibliografico {

    private int numeroEdicion;
    private String mesPublicacion;
    private String categoria;

    public Revista(String codigo,
                   String titulo,
                   boolean disponible,
                   boolean sePuedePrestar,
                   int numeroEdicion,
                   String mesPublicacion,
                   String categoria) {

        super(codigo, titulo, disponible, sePuedePrestar);

        this.numeroEdicion = numeroEdicion;
        this.mesPublicacion = mesPublicacion;
        this.categoria = categoria;
    }

    @Override
    public void mostrarInformacion() {

        super.mostrarInformacion();

        System.out.println("Numero de edicion: " + numeroEdicion);
        System.out.println("Mes de publicacion: " + mesPublicacion);
        System.out.println("Categoria: " + categoria);
    }
}