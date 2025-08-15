package ejercicio2;

import java.util.ArrayList;
import java.util.Comparator;

/**
 * Clase que gestiona un torneo de videojuegos,
 * permite inscribir jugadores, registrar puntajes y
 * mostrar la tabla de posiciones.
 */
public class Torneo {
    private ArrayList<Jugador> jugadores = new ArrayList<>();

    /**
     * Inscribe un jugador nuevo en el torneo.
     */
    public void inscribirJugador(Jugador jugador) {
        jugadores.add(jugador);
        System.out.println("Jugador inscrito: " + jugador.getNombre());
    }

    /**
     * Registra puntos para un jugador existente.
     */
    public void registrarPuntaje(String nombreJugador, int puntos) {
        for (Jugador j : jugadores) {
            if (j.getNombre().equalsIgnoreCase(nombreJugador)) {
                j.agregarPuntos(puntos);
                System.out.println("Puntaje actualizado.");
                return;
            }
        }
        System.out.println("Jugador no encontrado.");
    }

    /**
     * Muestra la tabla de posiciones ordenada de mayor a menor puntaje.
     */
    public void mostrarTablaDePosiciones() {
        jugadores.sort(Comparator.comparingInt(Jugador::getPuntaje).reversed());
        System.out.println("\n=== Tabla de Posiciones ===");
        for (Jugador j : jugadores) {
            System.out.println(j.getNombre() + " - " + j.getPuntaje() + " puntos");
        }
    }
}

