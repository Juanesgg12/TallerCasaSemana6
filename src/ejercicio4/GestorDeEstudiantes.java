package ejercicio4;

import java.util.ArrayList;

/**
 * Clase que administra una lista de estudiantes
 * y permite realizar operaciones sobre ellos.
 */
public class GestorDeEstudiantes {
    private ArrayList<Estudiante> estudiantes = new ArrayList<>();

    /**
     * Agrega un estudiante a la lista.
     */
    public void agregarEstudiante(Estudiante estudiante) {
        estudiantes.add(estudiante);
        System.out.println("Estudiante agregado: " + estudiante.getNombre());
    }

    /**
     * Calcula el promedio de un estudiante por su nombre.
     */
    public double calcularPromedio(String nombre) {
        for (Estudiante e : estudiantes) {
            if (e.getNombre().equalsIgnoreCase(nombre)) {
                return e.getPromedio();
            }
        }
        return -1; // Indica que no se encontró
    }

    /**
     * Retorna el estudiante con mayor promedio.
     */
    public Estudiante getMejorEstudiante() {
        if (estudiantes.isEmpty()) return null;
        Estudiante mejor = estudiantes.get(0);
        for (Estudiante e : estudiantes) {
            if (e.getPromedio() > mejor.getPromedio()) {
                mejor = e;
            }
        }
        return mejor;
    }

    /**
     * Muestra estudiantes cuyo promedio es mayor o igual a una nota mínima.
     */
    public void mostrarEstudiantesAprobados(int notaMinima) {
        System.out.println("Estudiantes aprobados:");
        for (Estudiante e : estudiantes) {
            if (e.getPromedio() >= notaMinima) {
                System.out.println(e.getNombre() + " - Promedio: " + e.getPromedio());
            }
        }
    }
}

