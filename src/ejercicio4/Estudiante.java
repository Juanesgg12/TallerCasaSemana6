package ejercicio4;

/**
 * Clase que representa un estudiante con nombre y un arreglo de notas.
 */
public class Estudiante {
    private String nombre;
    private int[] notas; // Arreglo con las calificaciones del estudiante

    public Estudiante(String nombre, int[] notas) {
        this.nombre = nombre;
        this.notas = notas;
    }

    public String getNombre() {
        return nombre;
    }

    /**
     * Calcula el promedio de las notas del estudiante.
     */
    public double getPromedio() {
        int suma = 0;
        for (int n : notas) {
            suma += n;
        }
        return (double) suma / notas.length;
    }
}
