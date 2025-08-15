package ejercicio1;

/**
 * Clase que representa un vuelo con un número, origen, destino
 * y un arreglo de asientos que pueden estar reservados o no.
 */
public class Vuelo {
    private String numeroVuelo; // Identificador del vuelo
    private String origen;      // Ciudad de origen
    private String destino;     // Ciudad de destino
    private boolean[] asientos; // true = reservado, false = disponible

    /**
     * Constructor de la clase Vuelo.
     * @param numeroVuelo Número de vuelo.
     * @param origen Ciudad de origen.
     * @param destino Ciudad de destino.
     * @param cantidadAsientos Cantidad total de asientos.
     */
    public Vuelo(String numeroVuelo, String origen, String destino, int cantidadAsientos) {
        this.numeroVuelo = numeroVuelo;
        this.origen = origen;
        this.destino = destino;
        this.asientos = new boolean[cantidadAsientos]; // Todos inician como false (disponibles)
    }

    public String getNumeroVuelo() {
        return numeroVuelo;
    }

    /**
     * Método para reservar un asiento.
     * @param numeroAsiento índice del asiento a reservar.
     * @return true si la reserva fue exitosa, false si no se pudo.
     */
    public boolean reservarAsiento(int numeroAsiento) {
        // Validamos que el número de asiento exista
        if (numeroAsiento < 0 || numeroAsiento >= asientos.length) return false;
        // Verificamos que no esté ya reservado
        if (asientos[numeroAsiento]) return false;
        asientos[numeroAsiento] = true; // Marcamos como reservado
        return true;
    }

    /**
     * Método para cancelar una reserva de asiento.
     * @param numeroAsiento índice del asiento a liberar.
     * @return true si se canceló la reserva, false si no se pudo.
     */
    public boolean cancelarReserva(int numeroAsiento) {
        if (numeroAsiento < 0 || numeroAsiento >= asientos.length) return false;
        if (!asientos[numeroAsiento]) return false; // No se puede cancelar si no está reservado
        asientos[numeroAsiento] = false; // Marcamos como disponible
        return true;
    }

    /**
     * Muestra por pantalla la disponibilidad de todos los asientos del vuelo.
     */
    public void verDisponibilidad() {
        System.out.println("Disponibilidad del vuelo " + numeroVuelo + ":");
        for (int i = 0; i < asientos.length; i++) {
            System.out.println("Asiento " + i + ": " + (asientos[i] ? "Reservado" : "Disponible"));
        }
    }
}

