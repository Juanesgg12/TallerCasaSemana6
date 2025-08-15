package ejercicio3;

/**
 * Clase que representa una cuenta bancaria
 * con saldo, número de cuenta y PIN de seguridad.
 */
public class CuentaBancaria {
    private String numeroCuenta; // Número identificador de la cuenta
    private double saldo;        // Saldo disponible
    private int pin;             // PIN de seguridad

    public CuentaBancaria(String numeroCuenta, double saldo, int pin) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.pin = pin;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    /**
     * Verifica si el PIN ingresado es correcto.
     */
    public boolean autenticar(int pin) {
        return this.pin == pin;
    }

    public double getSaldo() {
        return saldo;
    }

    /**
     * Deposita dinero en la cuenta.
     */
    public void depositar(double monto) {
        saldo += monto;
    }

    /**
     * Retira dinero si hay saldo suficiente.
     */
    public boolean retirar(double monto) {
        if (monto > saldo) {
            return false;
        }
        saldo -= monto;
        return true;
    }
}
