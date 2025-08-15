package ejercicio2;

import java.util.Scanner;

/**
 * Clase que contiene el menú y opciones para
 * gestionar un torneo de videojuegos.
 */
public class Ejercicio2 {
    private Torneo torneo = new Torneo(); // Objeto que administra el torneo
    private Scanner sc = new Scanner(System.in);

    public void iniciar() {
        int opcion;
        do {
            System.out.println("\n=== Gestión de Torneo de Videojuegos ===");
            System.out.println("1. Inscribir jugador");
            System.out.println("2. Registrar puntaje");
            System.out.println("3. Mostrar tabla de posiciones");
            System.out.println("0. Volver");
            System.out.print("Opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> inscribir();
                case 2 -> registrar();
                case 3 -> torneo.mostrarTablaDePosiciones();
                case 0 -> System.out.println("Volviendo al menú principal...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    /**
     * Registra un nuevo jugador en el torneo.
     */
    private void inscribir() {
        System.out.print("Nombre del jugador: ");
        String nombre = sc.next();
        torneo.inscribirJugador(new Jugador(nombre));
    }

    /**
     * Registra puntos para un jugador.
     */
    private void registrar() {
        System.out.print("Nombre del jugador: ");
        String nombre = sc.next();
        System.out.print("Puntos a agregar: ");
        int puntos = sc.nextInt();
        torneo.registrarPuntaje(nombre, puntos);
    }
}

