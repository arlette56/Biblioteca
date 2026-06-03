package model;

public class Libro extends MaterialBibliografico {

    private String autor;
    private String isbn;
    private String editorial;
    private int numeroPaginas;

    public Libro(String codigo,
                 String titulo,
                 boolean disponible,
                 boolean sePuedePrestar,
                 String autor,
                 String isbn,
                 String editorial,
                 int numeroPaginas) {

        super(codigo, titulo, disponible, sePuedePrestar);

        this.autor = autor;
        this.isbn = isbn;
        this.editorial = editorial;
        this.numeroPaginas = numeroPaginas;
    }

    @Override
    public void mostrarInformacion() {

        super.mostrarInformacion();

        System.out.println("Autor: " + autor);
        System.out.println("ISBN: " + isbn);
        System.out.println("editorial" + editorial);
        System.out.println("numeroPaginas" + numeroPaginas);
    }
}