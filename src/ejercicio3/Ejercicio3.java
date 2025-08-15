package ejercicio3;

import java.util.Scanner;

/**
 * Clase que contiene el menú y opciones
 * para simular un cajero automático.
 */
public class Ejercicio3 {
    private CajeroAutomatico cajero = new CajeroAutomatico();
    private Scanner sc = new Scanner(System.in);

    /**
     * Constructor: añade cuentas de ejemplo.
     */
    public Ejercicio3() {
        cajero.agregarCuenta(new CuentaBancaria("123", 1000, 1111));
        cajero.agregarCuenta(new CuentaBancaria("456", 500, 2222));
    }

    public void iniciar() {
        // Ingreso de credenciales
        System.out.print("Número de cuenta: ");
        String cuenta = sc.next();
        System.out.print("PIN: ");
        int pin = sc.nextInt();

        // Validación
        if (!cajero.iniciarSesion(cuenta, pin)) {
            System.out.println("Credenciales incorrectas.");
            return;
        }

        int opcion;
        do {
            System.out.println("\n=== Cajero Automático ===");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Depositar");
            System.out.println("3. Retirar");
            System.out.println("0. Cerrar sesión");
            System.out.print("Opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> System.out.println("Saldo: $" + cajero.consultarSaldo());
                case 2 -> {
                    System.out.print("Monto a depositar: ");
                    double dep = sc.nextDouble();
                    cajero.depositar(dep);
                }
                case 3 -> {
                    System.out.print("Monto a retirar: ");
                    double ret = sc.nextDouble();
                    if (!cajero.retirar(ret)) {
                        System.out.println("Fondos insuficientes.");
                    }
                }
                case 0 -> cajero.cerrarSesion();
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }
}

