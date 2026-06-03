import java.util.Scanner;

import model.*;
import service.BibliotecaService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BibliotecaService biblioteca = new BibliotecaService();

        int opcion;

        do {

            System.out.println("\n===== SISTEMA DE BIBLIOTECA =====");
            System.out.println("1. Registrar Libro");
            System.out.println("2. Registrar Revista");
            System.out.println("3. Registrar Periodico");
            System.out.println("4. Registrar Tesis");
            System.out.println("5. Mostrar Materiales");
            System.out.println("6. Salir");
            System.out.print("Opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:

                    System.out.print("Codigo: ");
                    String codigo = sc.nextLine();

                    System.out.print("Titulo: ");
                    String titulo = sc.nextLine();

                    System.out.print("Autor: ");
                    String autor = sc.nextLine();

                    System.out.print("ISBN: ");
                    String isbn = sc.nextLine();

                    System.out.print("Editorial: ");
                    String editorial = sc.nextLine();

                    System.out.print("Numero de paginas: ");
                    int paginas = sc.nextInt();
                    sc.nextLine();

                    Libro libro = new Libro(
                            codigo,
                            titulo,
                            true,
                            true,
                            autor,
                            isbn,
                            editorial,
                            paginas);

                    biblioteca.agregarMaterial(libro);

                    break;

                case 2:

                    System.out.print("Codigo: ");
                    codigo = sc.nextLine();

                    System.out.print("Titulo: ");
                    titulo = sc.nextLine();

                    System.out.print("Numero de edicion: ");
                    int edicion = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Mes de publicacion: ");
                    String mes = sc.nextLine();

                    System.out.print("Categoria: ");
                    String categoria = sc.nextLine();

                    Revista revista = new Revista(
                            codigo,
                            titulo,
                            true,
                            true,
                            edicion,
                            mes,
                            categoria);

                    biblioteca.agregarMaterial(revista);

                    break;

                case 3:

                    System.out.print("Codigo: ");
                    codigo = sc.nextLine();

                    System.out.print("Titulo: ");
                    titulo = sc.nextLine();

                    System.out.print("Fecha de publicacion: ");
                    String fecha = sc.nextLine();

                    System.out.print("Nombre del periodico: ");
                    String nombrePeriodico = sc.nextLine();

                    System.out.print("Seccion principal: ");
                    String seccion = sc.nextLine();

                    Periodico periodico = new Periodico(
                            codigo,
                            titulo,
                            true,
                            true,
                            fecha,
                            nombrePeriodico,
                            seccion);

                    biblioteca.agregarMaterial(periodico);

                    break;

                case 4:

                    System.out.print("Codigo: ");
                    codigo = sc.nextLine();

                    System.out.print("Titulo: ");
                    titulo = sc.nextLine();

                    System.out.print("Autor: ");
                    autor = sc.nextLine();

                    System.out.print("Carrera: ");
                    String carrera = sc.nextLine();

                    System.out.print("Año de publicacion: ");
                    int anio = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Director de tesis: ");
                    String director = sc.nextLine();

                    Tesis tesis = new Tesis(
                            codigo,
                            titulo,
                            true,
                            autor,
                            carrera,
                            anio,
                            director);

                    biblioteca.agregarMaterial(tesis);

                    break;

                case 5:

                    biblioteca.mostrarMateriales();

                    break;

                case 6:

                    System.out.println("Sistema finalizado.");
                    break;

                default:

                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 6);

        sc.close();
    }
}