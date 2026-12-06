package com.playlist;

import java.util.Scanner;

public class Main {
    private static ListaReproduccion playlist = new ListaReproduccion();
    private static Scanner sc = new Scanner(System.in);
    private static int siguienteId = 1;

    public static void main(String[] args) {
        cargarEjemplos();
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Opción: ");
            System.out.println();
            switch (opcion) {
                case 1:
                    insertarInicio();
                    break;
                case 2:
                    insertarFinal();
                    break;
                case 3:
                    insertarDespuesDe();
                    break;
                case 4:
                    insertarEnPosicion();
                    break;
                case 5:
                    buscarTitulo();
                    break;
                case 6:
                    buscarArtista();
                    break;
                case 7:
                    eliminarId();
                    break;
                case 8:
                    eliminarTitulo();
                    break;
                case 9:
                    playlist.avanzar();
                    break;
                case 10:
                    playlist.mostrarActual();
                    break;
                case 11:
                    playlist.mostrarDuracionTotal();
                    break;
                case 12:
                    playlist.mostrarLista();
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
            System.out.println();
        } while (opcion != 0);
        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("========== GESTOR DE PLAYLIST ==========");
        System.out.println("1.  Insertar al inicio (Reproducir siguiente)");
        System.out.println("2.  Insertar al final (Agregar a la cola)");
        System.out.println("3.  Insertar después de una canción (por id)");
        System.out.println("4.  Insertar en posición");
        System.out.println("5.  Buscar por título");
        System.out.println("6.  Buscar por artista");
        System.out.println("7.  Eliminar por id");
        System.out.println("8.  Eliminar por título");
        System.out.println("9.  Avanzar a la siguiente canción");
        System.out.println("10. Mostrar canción actual");
        System.out.println("11. Mostrar duración total");
        System.out.println("12. Mostrar playlist completa");
        System.out.println("0.  Salir");
        System.out.println("========================================");
    }

    private static Cancion leerCancion() {
        int id = siguienteId++;
        System.out.print("Título: ");
        String titulo = sc.nextLine().trim();
        System.out.print("Artista: ");
        String artista = sc.nextLine().trim();
        int duracion = leerEntero("Duración en segundos: ");
        return new Cancion(id, titulo, artista, duracion);
    }

    private static void insertarInicio() {
        System.out.println("Insertar al inicio:");
        playlist.insertarAlInicio(leerCancion());
    }

    private static void insertarFinal() {
        System.out.println("Agregar a la cola:");
        playlist.insertarAlFinal(leerCancion());
    }

    private static void insertarDespuesDe() {
        int idRef = leerEntero("Id de la canción de referencia: ");
        System.out.println("Datos de la nueva canción:");
        playlist.insertarDespuesDe(idRef, leerCancion());
    }

    private static void insertarEnPosicion() {
        int pos = leerEntero("Posición (0 = inicio): ");
        System.out.println("Datos de la nueva canción:");
        playlist.insertarEnPosicion(pos, leerCancion());
    }

    private static void buscarTitulo() {
        System.out.print("Título a buscar: ");
        String titulo = sc.nextLine().trim();
        playlist.buscarPorTitulo(titulo);
    }

    private static void buscarArtista() {
        System.out.print("Artista a buscar: ");
        String artista = sc.nextLine().trim();
        playlist.buscarPorArtista(artista);
    }

    private static void eliminarId() {
        int id = leerEntero("Id a eliminar: ");
        playlist.eliminarPorId(id);
    }

    private static void eliminarTitulo() {
        System.out.print("Título a eliminar: ");
        String titulo = sc.nextLine().trim();
        playlist.eliminarPorTitulo(titulo);
    }

    private static void cargarEjemplos() {
        playlist.insertarAlFinal(new Cancion(siguienteId++, "Bohemian Rhapsody", "Queen", 354));
        playlist.insertarAlFinal(new Cancion(siguienteId++, "Billie Jean", "Michael Jackson", 294));
        playlist.insertarAlFinal(new Cancion(siguienteId++, "Smells Like Teen Spirit", "Nirvana", 301));
        playlist.insertarAlFinal(new Cancion(siguienteId++, "Shape of You", "Ed Sheeran", 233));
        playlist.insertarAlFinal(new Cancion(siguienteId++, "Blinding Lights", "The Weeknd", 200));
        System.out.println("(Se cargaron 5 canciones de ejemplo)\n");
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = sc.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("  Ingresa un número válido.");
            }
        }
    }
}
