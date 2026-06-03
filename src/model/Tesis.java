package model;

public class Tesis extends MaterialBibliografico {

    private String autor;
    private String carrera;
    private int anioPublicacion;
    private String directorTesis;

    public Tesis(String codigo,
                 String titulo,
                 boolean disponible,
                 String autor,
                 String carrera,
                 int anioPublicacion,
                 String directorTesis) {

        super(codigo, titulo, disponible, false);

        this.autor = autor;
        this.carrera = carrera;
        this.anioPublicacion = anioPublicacion;
        this.directorTesis = directorTesis;
    }

    @Override
    public void mostrarInformacion() {

        super.mostrarInformacion();

        System.out.println("Autor: " + autor);
        System.out.println("Carrera: " + carrera);
        System.out.println("Año: " + anioPublicacion);
        System.out.println("Director: " + directorTesis);
    }

        @Override
    public boolean puedePrestarse() {
    return false;
    }

}