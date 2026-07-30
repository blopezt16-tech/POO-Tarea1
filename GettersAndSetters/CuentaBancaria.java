package GettersAndSetters;

public class CuentaBancaria {
    private String titular;
    private double saldo;
    private int pin;

    public CuentaBancaria(String titular, double saldoInicial, int pin) {
        this.titular = titular;
        this.saldo = saldoInicial;
        this.pin = pin;
    }

    public void retirar(double monto, int pinIngresado) {
        if (this.pin == pinIngresado) {
            if (monto > 0 && monto <= saldo) {
                saldo -= monto;
                System.out.println("Retiro exitoso. Saldo restante: Q" + saldo);
            } else {
                System.out.println("Monto inválido o saldo insuficiente.");
            }
        } else {
            System.out.println("Error: PIN incorrecto. Retiro denegado.");
        }
    }
}