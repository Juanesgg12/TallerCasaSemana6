package menu;

/**
 * Clase principal que inicia el programa y muestra el menú principal.
 */
public class Main {
    public static void main(String[] args) {
        // Creamos una instancia del menú principal y lo mostramos
        menu.MenuPrincipal menu = new menu.MenuPrincipal();
        menu.mostrarMenu();
    }
}
