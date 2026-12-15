import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Javacito {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Libro> biblioteca = new ArrayList<>();
        int eleccion;
        boolean func = true;
        String titulo;
        String author;
        Libro libro;
        LocalDate fechaDePublicacion;
        int numeroPaginas;

        while (func) { 
            try {
                System.out.println("Pon 1.añadir libro   2.Mostrar   3.Pestar   4.Devolver   5.Salir    6.buscar por titulo   7.buscar por autor    8.mostrar libros disponibles    9.mostrar libros prestados");
                eleccion = sc.nextInt();
                sc.nextLine();
                switch (eleccion) {
                    case 1:
                        System.out.println("introduce tu tituto");
                        titulo = sc.nextLine();
                        System.out.println("introduce el autor");
                        author = sc.nextLine();
                        System.out.println("Introduce el año del libro");
                        int anio = sc.nextInt();
                        System.out.println("introsuce el mes");
                        int mes = sc.nextInt();
                        System.out.println("introduce el dia del libro");
                        int dia = sc.nextInt();
                        fechaDePublicacion = LocalDate.of(anio, mes, dia);
                        System.out.println("Dime cuantas paginas tiene");
                        numeroPaginas = sc.nextInt();
                        libro = new Libro(titulo, author, fechaDePublicacion, numeroPaginas);
                        biblioteca.add(libro);
                        break;
                    case 2:
                        if(biblioteca.isEmpty()){
                            System.out.println("No hay libros en la biblioteca");
                        }else{
                            String listaLibros = "";
                            for (Libro libros : biblioteca) {
                                listaLibros += libros.toString() + "\n";
                            }
                            System.out.println(listaLibros);
                        }
                        break;
                    case 3:
                        operacionConLibro(biblioteca, true, sc);
                        break;
                    case 4:
                        operacionConLibro(biblioteca, false, sc);
                        break;
                    case 5:
                        func = false;
                        break;
                    case 6:
                        System.out.println("Pon el titulo del libro");
                        String tituloBusca = sc.nextLine();
                        for (Libro libron : biblioteca) {
                            if (libron.getNombre().trim().equalsIgnoreCase(tituloBusca.trim())) {
                                System.out.println(libron.toString());
                            }
                        }
                        break;
                    case 7:
                        System.out.println("Pon el autor del libro");
                        String autorBusca = sc.nextLine();
                        for (Libro libron : biblioteca) {
                            if (libron.getAuthor().trim().equalsIgnoreCase(autorBusca.trim())) {
                                System.out.println(libron.toString());
                            }
                        }
                        break;
                    case 8:
                        if(biblioteca.isEmpty()){
                            System.out.println("No hay libros en la biblioteca");
                        }else{
                            String listaLibros = "";
                            for (Libro libros : biblioteca) {
                                if (!libros.isPrestado()) {
                                    listaLibros += libros.toString() + "\n";
                                }
                            }
                            System.out.println(listaLibros);
                        }
                        break;
                    case 9:
                        if(biblioteca.isEmpty()){
                            System.out.println("No hay libros en la biblioteca");
                        }else{
                            String listaLibros = "";
                            for (Libro libros : biblioteca) {
                                if (libros.isPrestado()) {
                                    listaLibros += libros.toString() + "\n";
                                }
                            }
                            System.out.println(listaLibros);
                        }
                        break;
                    default:
                        System.out.println("Pusiste algo otro");
                }
            } catch (Exception e) {
                System.out.println(e);
                sc.nextLine();
            }
        }
        sc.close();
    }
    public static void operacionConLibro(ArrayList<Libro> biblioteca, boolean prestado, Scanner sc){
        boolean encontrado = false;
        System.out.println("Pon el nombre del libro");
        if(biblioteca.isEmpty()){
            System.out.println("No hay libros en la biblioteca");
        }else{
            String listaLibros = "";
            for (Libro libros : biblioteca) {
                listaLibros += libros.toString() + "\n";
            }
            System.out.println(listaLibros);
            String comparador = sc.nextLine();
            for (Libro libros : biblioteca) {
                if(libros.getNombre().equalsIgnoreCase(comparador)) {
                    encontrado = true;
                    if(prestado) libros.prestar();
                    else libros.devolver();
                    break;
                }
            }
            if(!encontrado) System.out.println("Libro no encontrado");
        }
    }
}