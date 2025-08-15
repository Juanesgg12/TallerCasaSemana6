package ejercicio4;

import java.util.Scanner;

/**
 * Clase que contiene el menú y opciones para
 * procesar datos de estudiantes.
 */
public class Ejercicio4 {
    private GestorDeEstudiantes gestor = new GestorDeEstudiantes();
    private Scanner sc = new Scanner(System.in);

    public void iniciar() {
        int opcion;
        do {
            System.out.println("\n=== Procesador de Datos de Estudiantes ===");
            System.out.println("1. Agregar estudiante");
            System.out.println("2. Calcular promedio");
            System.out.println("3. Mostrar mejor estudiante");
            System.out.println("4. Mostrar estudiantes aprobados");
            System.out.println("0. Volver");
            System.out.print("Opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> agregar();
                case 2 -> promedio();
                case 3 -> mejor();
                case 4 -> aprobados();
                case 0 -> System.out.println("Volviendo al menú principal...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    /**
     * Agrega un nuevo estudiante y sus notas.
     */
    private void agregar() {
        System.out.print("Nombre: ");
        String nombre = sc.next();
        System.out.print("Cantidad de notas: ");
        int cantidad = sc.nextInt();
        int[] notas = new int[cantidad];
        for (int i = 0; i < cantidad; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = sc.nextInt();
        }
        gestor.agregarEstudiante(new Estudiante(nombre, notas));
    }

    /**
     * Calcula el promedio de un estudiante específico.
     */
    private void promedio() {
        System.out.print("Nombre: ");
        String nombre = sc.next();
        double prom = gestor.calcularPromedio(nombre);
        if (prom >= 0) {
            System.out.println("Promedio: " + prom);
        } else {
            System.out.println("Estudiante no encontrado.");
        }
    }

    /**
     * Muestra el mejor estudiante según promedio.
     */
    private void mejor() {
        Estudiante mejor = gestor.getMejorEstudiante();
        if (mejor != null) {
            System.out.println("Mejor estudiante: " + mejor.getNombre() + " - Promedio: " + mejor.getPromedio());
        } else {
            System.out.println("No hay estudiantes.");
        }
    }

    /**
     * Muestra los estudiantes aprobados según nota mínima.
     */
    private void aprobados() {
        System.out.print("Nota mínima: ");
        int nota = sc.nextInt();
        gestor.mostrarEstudiantesAprobados(nota);
    }
}
