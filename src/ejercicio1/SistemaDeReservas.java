package ejercicio1;

import java.util.ArrayList;

/**
 * Clase que gestiona una lista de vuelos y sus reservas.
 */
public class SistemaDeReservas {
    private ArrayList<Vuelo> vuelos = new ArrayList<>(); // Lista de vuelos disponibles

    /**
     * Agrega un nuevo vuelo al sistema.
     * @param vuelo objeto Vuelo a registrar.
     */
    public void crearVuelo(Vuelo vuelo) {
        vuelos.add(vuelo);
        System.out.println("Vuelo creado con éxito.");
    }

    /**
     * Busca un vuelo por su número.
     * @param numeroVuelo código del vuelo.
     * @return objeto Vuelo si se encuentra, null si no existe.
     */
    public Vuelo buscarVuelo(String numeroVuelo) {
        for (Vuelo v : vuelos) {
            if (v.getNumeroVuelo().equalsIgnoreCase(numeroVuelo)) {
                return v;
            }
        }
        return null; // No encontrado
    }

    /**
     * Reserva un asiento en un vuelo.
     */
    public void reservarAsiento(String numeroVuelo, int numeroAsiento) {
        Vuelo v = buscarVuelo(numeroVuelo);
        if (v != null && v.reservarAsiento(numeroAsiento)) {
            System.out.println("Asiento reservado correctamente.");
        } else {
            System.out.println("No se pudo reservar el asiento.");
        }
    }

    /**
     * Cancela la reserva de un asiento en un vuelo.
     */
    public void cancelarReserva(String numeroVuelo, int numeroAsiento) {
        Vuelo v = buscarVuelo(numeroVuelo);
        if (v != null && v.cancelarReserva(numeroAsiento)) {
            System.out.println("Reserva cancelada correctamente.");
        } else {
            System.out.println("No se pudo cancelar la reserva.");
        }
    }

    /**
     * Muestra la disponibilidad de un vuelo específico.
     */
    public void verDisponibilidad(String numeroVuelo) {
        Vuelo v = buscarVuelo(numeroVuelo);
        if (v != null) {
            v.verDisponibilidad();
        } else {
            System.out.println("Vuelo no encontrado.");
        }
    }
}
