package objetos;

public class CuentaCrypto {

    private double saldo;

    public CuentaCrypto(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public synchronized boolean retirar(double cantidad, String nombreCajero) {
        try {
            System.out.println("El Cajero " + nombreCajero + " intenta retirar " + cantidad);
            if (this.saldo >= cantidad) {
                Thread.sleep(2000);
                this.saldo -= cantidad;
                System.out.println("Se ha retirado " + cantidad + ". Saldo actual: " + this.saldo);
                return true;
            } else {
                System.out.println("Saldo insuficiente para el cajero " + nombreCajero);
                return false;
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("La operación fue interrumpida");
            return false;
        }
    }

    public synchronized boolean depositar(double cantidad, String nombreCajero) {
        try {
            System.out.println("El Cajero " + nombreCajero + " deposita " + cantidad);
            Thread.sleep(2000);
            this.saldo += cantidad;
            System.out.println("Se ha depositado " + cantidad + ". Saldo actual: " + this.saldo);
            return true;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("La operación fue interrumpida");
            return false;
        }
    }

    public synchronized double getSaldo() {
        return this.saldo;
    }
}