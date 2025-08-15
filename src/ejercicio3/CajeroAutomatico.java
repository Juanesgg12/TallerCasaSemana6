package ejercicio3;

import java.util.ArrayList;

/**
 * Clase que simula un cajero automático con varias cuentas.
 */
public class CajeroAutomatico {
    private ArrayList<CuentaBancaria> cuentas = new ArrayList<>(); // Lista de cuentas
    private CuentaBancaria cuentaActual; // Cuenta en sesión

    /**
     * Agrega una cuenta al cajero.
     */
    public void agregarCuenta(CuentaBancaria cuenta) {
        cuentas.add(cuenta);
    }

    /**
     * Inicia sesión si el número de cuenta y PIN son correctos.
     */
    public boolean iniciarSesion(String numeroCuenta, int pin) {
        for (CuentaBancaria c : cuentas) {
            if (c.getNumeroCuenta().equals(numeroCuenta) && c.autenticar(pin)) {
                cuentaActual = c;
                return true;
            }
        }
        return false;
    }

    /**
     * Cierra la sesión actual.
     */
    public void cerrarSesion() {
        cuentaActual = null;
    }

    /**
     * Devuelve el saldo de la cuenta en sesión.
     */
    public double consultarSaldo() {
        if (cuentaActual != null) {
            return cuentaActual.getSaldo();
        }
        throw new IllegalStateException("No hay sesión iniciada.");
    }

    /**
     * Deposita dinero en la cuenta en sesión.
     */
    public void depositar(double monto) {
        if (cuentaActual != null) {
            cuentaActual.depositar(monto);
        }
    }

    /**
     * Retira dinero si es posible.
     */
    public boolean retirar(double monto) {
        if (cuentaActual != null) {
            return cuentaActual.retirar(monto);
        }
        return false;
    }
}
