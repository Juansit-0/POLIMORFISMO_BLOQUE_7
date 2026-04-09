package Bloque7;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {

        String titulo;
        double precio;
        int anioPublicacion;
        int numeroPaginas;

        Scanner input = new Scanner(System.in);

        System.out.println("Bienvenido a la editorial");
        System.out.println("vamos a creaar un libro");
        System.out.println("cual es el titulo del libro?");
        titulo = input.nextLine();
        System.out.println("cual es el precio del libro?");
        precio = input.nextDouble();
        System.out.println("cual es el año del libro?");
        anioPublicacion = input.nextInt();
        System.out.println("cual es el numero de paginas del libro?");
        numeroPaginas = input.nextInt();

        Libro miLibro=new Libro(titulo,precio,anioPublicacion,numeroPaginas);
        System.out.println(miLibro);

        System.out.println("Ahora Vamos A Crear un Video");
        input.nextLine();
        System.out.print("Título del video: ");
        String tituloVideo = input.nextLine();
        System.out.print("Precio del video: ");
        double precioVideo = input.nextDouble();
        input.nextLine();
        System.out.print("Duración en horas: ");
        float duracionHoras = input.nextFloat();
        input.nextLine();
        System.out.println("Seleccione el idioma:");
        System.out.println("  1. ESPAÑOL");
        System.out.println("  2. INGLES");
        System.out.println("  3. PORTUGUES");
        System.out.print("Opción: ");
        int opcionIdioma = input.nextInt();
        input.nextLine();
        Idioma idioma;
        switch (opcionIdioma) {
            case 2:  idioma = Idioma.INGLES;    break;
            case 3:  idioma = Idioma.PORTUGUES; break;
            default: idioma = Idioma.ESPANIOL;   break;
        }

        Video miVideo = new Video(tituloVideo, precioVideo, idioma, duracionHoras);
        System.out.println("Video creado: " + miVideo);

        input.close();
    }
}

