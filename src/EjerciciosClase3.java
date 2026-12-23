public class EjerciciosClase3 {
    public static void main(String[] args) {
        Producto p = new Producto("PROD-001", "CLI-100", 5000.0);
        p.consultarEstado();
        System.out.println("=== Paso 1: Caja de Ahorro ===");
        CajaAhorro ca = new CajaAhorro("CA-001", "CLI-100", 5000.0);
        ca.retirar(1000.0);
        ca.retirar(6000.0);
        ca.consultarEstado();

        System.out.println("\n=== Paso 2: Cuenta Corriente ===");
        CuentaCorriente cc = new CuentaCorriente("CC-001", "CLI-100", 1000.0, 2000.0);
        cc.retirar(2500.0);
        cc.retirar(1000.0);
        cc.consultarEstado();

        System.out.println("\n=== Paso 3: Plazo Fijo ===");
        PlazoFijo pf = new PlazoFijo("PF-001", "CLI-100", 10000.0, 30, 45.0);
        pf.simularVencimiento();

        System.out.println("\n=== Paso 4: Tarjeta de Crédito ===");
        TarjetaCredito tc = new TarjetaCredito("TC-001", "CLI-100", 50000.0);
        tc.pagarConTarjeta(15000.0);
        tc.pagarConTarjeta(40000.0);
        tc.pagarTarjeta(5000.0);
        tc.consultarEstado();
    }
}

class Producto {
    protected String numeroProducto;
    protected String clienteId;
    protected double saldo;

    public Producto(String numeroProducto, String clienteId, double saldo) {
        this.numeroProducto = numeroProducto;
        this.clienteId = clienteId;
        this.saldo = saldo;
    }

    public void consultarEstado() {
        System.out.println("Producto: " + numeroProducto + " | Saldo actual: $" + saldo);
    }
}
class CuentaBancaria extends Producto {

    public CuentaBancaria(String numeroProducto, String clienteId, double saldo) {
        super(numeroProducto, clienteId, saldo);
    }

    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.printf("Depósito exitoso de $%.2f. Nuevo saldo: $%.2f%n", monto, saldo);
        } else {
            System.out.println("Error: el monto a depositar debe ser positivo.");
        }
    }

    public void retirar(double monto) {
        if (monto <= 0) {
            System.out.println("Error: el monto a retirar debe ser positivo.");
        } else if (monto > saldo) {
            System.out.println("Alerta: fondos insuficientes.");
        } else {
            saldo -= monto;
            System.out.printf("Retiro exitoso de $%.2f. Nuevo saldo: $%.2f%n", monto, saldo);
        }
    }
}
class CajaAhorro extends CuentaBancaria {

    public CajaAhorro(String numeroProducto, String clienteId, double saldo) {
        super(numeroProducto, clienteId, saldo);
    }
}
class CuentaCorriente extends CuentaBancaria {
    private double limiteSobregiro;

    public CuentaCorriente(String numeroProducto, String clienteId, double saldo, double limiteSobregiro) {
        super(numeroProducto, clienteId, saldo);
        this.limiteSobregiro = limiteSobregiro;
    }

    @Override
    public void retirar(double monto) {
        if (monto <= 0) {
            System.out.println("Error: el monto a retirar debe ser positivo.");
        } else if (saldo - monto < -limiteSobregiro) {
            System.out.println("Operacion rechazada: supera el limite de sobregiro autorizado.");
        } else {
            saldo -= monto;
            System.out.printf("Retiro exitoso de $%.2f. Nuevo saldo: $%.2f%n", monto, saldo);
        }
    }
}
class PlazoFijo extends Producto {
    private int plazoDias;
    private double tasaInteres;

    public PlazoFijo(String numeroProducto, String clienteId, double saldo, int plazoDias, double tasaInteres) {
        super(numeroProducto, clienteId, saldo);
        this.plazoDias = plazoDias;
        this.tasaInteres = tasaInteres;
    }

    public void simularVencimiento() {
        double ganancia = saldo * (tasaInteres / 100.0) * (plazoDias / 365.0);
        double total = saldo + ganancia;
        System.out.printf("Simulacion Plazo Fijo (%d dias al %.1f%%):%n", plazoDias, tasaInteres);
        System.out.printf("Capital: $%.2f | Intereses ganados: $%.2f | Total al vencimiento: $%.2f%n",
                saldo, ganancia, total);
    }
}
class TarjetaCredito extends Producto {
    private double limiteCredito;

    public TarjetaCredito(String numeroProducto, String clienteId, double limiteCredito) {
        super(numeroProducto, clienteId, 0.0);
        this.limiteCredito = limiteCredito;
    }

    public void pagarConTarjeta(double monto) {
        if (monto <= 0) {
            System.out.println("Error: el monto de la compra debe ser positivo.");
        } else if (saldo + monto > limiteCredito) {
            System.out.println("Operacion rechazada: credito insuficiente.");
        } else {
            saldo += monto;
            System.out.printf("Compra aprobada por $%.2f. Deuda actual: $%.2f%n", monto, saldo);
        }
    }

    public void pagarTarjeta(double monto) {
        if (monto <= 0) {
            System.out.println("Error: el monto a pagar debe ser positivo.");
        } else {
            saldo -= monto;
            System.out.printf("Pago recibido por $%.2f. Deuda actual: $%.2f%n", monto, saldo);
        }
    }
}