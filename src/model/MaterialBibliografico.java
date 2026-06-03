package model;

public class MaterialBibliografico {

    protected String codigo;
    protected String titulo;
    protected boolean disponible;
    protected boolean sePuedePrestar;

    public MaterialBibliografico(String codigo, String titulo,
                                 boolean disponible,
                                 boolean sePuedePrestar) {

        this.codigo = codigo;
        this.titulo = titulo;
        this.disponible = disponible;
        this.sePuedePrestar = sePuedePrestar;
    }

    public boolean puedePrestarse() {
        return sePuedePrestar;
    }

    public void mostrarInformacion() {

        System.out.println("Codigo: " + codigo);
        System.out.println("Titulo: " + titulo);
        System.out.println("Disponible: " + disponible);
    }
}