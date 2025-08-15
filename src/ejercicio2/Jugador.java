package ejercicio2;

/**
 * Clase que representa a un jugador en un torneo,
 * con su nombre y puntaje acumulado.
 */
public class Jugador {
    private String nombre; // Nombre del jugador
    private int puntaje;   // Puntaje acumulado

    /**
     * Constructor del jugador, inicia con 0 puntos.
     */
    public Jugador(String nombre) {
        this.nombre = nombre;
        this.puntaje = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public int getPuntaje() {
        return puntaje;
    }

    /**
     * Agrega puntos al puntaje total del jugador.
     */
    public void agregarPuntos(int puntos) {
        this.puntaje += puntos;
    }
}
