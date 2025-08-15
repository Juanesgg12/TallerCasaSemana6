package ejercicio1;

import java.util.Scanner;

/**
 * Clase que contiene el menú y las opciones
 * para interactuar con el Sistema de Reservas de Vuelos.
 */
public class Ejercicio1 {
    private SistemaDeReservas sistema = new SistemaDeReservas(); // Objeto que maneja los vuelos
    private Scanner sc = new Scanner(System.in); // Para leer datos del usuario

    /**
     * Inicia el submenú del ejercicio.
     */
    public void iniciar() {
        int opcion;
        do {
            System.out.println("\n=== Sistema de Reservas de Vuelos ===");
            System.out.println("1. Crear vuelo");
            System.out.println("2. Reservar asiento");
            System.out.println("3. Cancelar reserva");
            System.out.println("4. Ver disponibilidad");
            System.out.println("0. Volver");
            System.out.print("Opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> crearVuelo();
                case 2 -> reservar();
                case 3 -> cancelar();
                case 4 -> disponibilidad();
                case 0 -> System.out.println("Volviendo al menú principal...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0); // Se repite hasta que el usuario elija salir
    }

    /**
     * Permite registrar un nuevo vuelo.
     */
    private void crearVuelo() {
        System.out.print("Número de vuelo: ");
        String num = sc.next();
        System.out.print("Origen: ");
        String origen = sc.next();
        System.out.print("Destino: ");
        String destino = sc.next();
        System.out.print("Cantidad de asientos: ");
        int cant = sc.nextInt();
        sistema.crearVuelo(new Vuelo(num, origen, destino, cant));
    }

    /**
     * Permite reservar un asiento en un vuelo.
     */
    private void reservar() {
        System.out.print("Número de vuelo: ");
        String num = sc.next();
        System.out.print("Número de asiento: ");
        int asiento = sc.nextInt();
        sistema.reservarAsiento(num, asiento);
    }

    /**
     * Permite cancelar una reserva.
     */
    private void cancelar() {
        System.out.print("Número de vuelo: ");
        String num = sc.next();
        System.out.print("Número de asiento: ");
        int asiento = sc.nextInt();
        sistema.cancelarReserva(num, asiento);
    }

    /**
     * Muestra la disponibilidad de asientos de un vuelo.
     */
    private void disponibilidad() {
        System.out.print("Número de vuelo: ");
        String num = sc.next();
        sistema.verDisponibilidad(num);
    }
}

