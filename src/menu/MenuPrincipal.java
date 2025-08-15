
package menu;
import java.util.Scanner;
import ejercicio1.Ejercicio1;
import ejercicio2.Ejercicio2;
import ejercicio3.Ejercicio3;
import ejercicio4.Ejercicio4;

/**
 * Clase que muestra el menú principal del sistema y permite
 * acceder a cada uno de los ejercicios.
 */
public class MenuPrincipal {

    /**
     * Método que despliega el menú principal y controla
     * la navegación entre ejercicios.
     */
    public void mostrarMenu() {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Sistema de Reservas de Vuelos");
            System.out.println("2. Torneo de Videojuegos");
            System.out.println("3. Simulador de Cajero Automático");
            System.out.println("4. Procesador de Datos de Estudiantes");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            // Llamada a cada ejercicio según la opción
            switch (opcion) {
                case 1 -> new Ejercicio1().iniciar();
                case 2 -> new Ejercicio2().iniciar();
                case 3 -> new Ejercicio3().iniciar();
                case 4 -> new Ejercicio4().iniciar();
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0); // Repite hasta que el usuario elija salir
    }
}

