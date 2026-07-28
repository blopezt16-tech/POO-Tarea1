package Encapsulacion;

public class Cuenta {

    private String titular;
    private double saldo;

    public Cuenta(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public void depositar(double monto) {
        if (monto <= 0) {
            System.out.println("Monto de depósito inválido.");
            return;
        }
        saldo += monto;
        System.out.printf("Depósito de Q%.2f realizado. Saldo actual: Q%.2f%n", monto, saldo);
    }

    public void retirar(double monto) {
        if (monto <= 0) {
            System.out.println("Monto de retiro inválido.");
            return;
        }
        if (monto > saldo) {
            System.out.printf("Retiro rechazado: saldo insuficiente (saldo actual: Q%.2f)%n", saldo);
            return;
        }
        saldo -= monto;
        System.out.printf("Retiro de Q%.2f realizado. Saldo actual: Q%.2f%n", monto, saldo);
    }

    public void mostrarSaldo() {
        System.out.printf("Titular: %s | Saldo final: Q%.2f%n", titular, saldo);
    }

    public String getTitular() { return titular; }
    public double getSaldo() { return saldo; }
}
