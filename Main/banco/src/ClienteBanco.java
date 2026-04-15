public class ClienteBanco {

    // Atributos
    private String nombre;
    private String numeroCuenta;
    private double saldo;
    private double montoDeposito;
    private double montoRetiro;

    // Constructor
    public ClienteBanco(String nombre, String numeroCuenta, double saldo) {
        this.nombre = nombre;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setMontoDeposito(double montoDeposito) {
        this.montoDeposito = montoDeposito;
    }

    public void setMontoRetiro(double montoRetiro) {
        this.montoRetiro = montoRetiro;
    }

    // Métodos de cálculo
    public void calcularDeposito() {
        saldo += montoDeposito;
    }

    public void calcularRetiro() {
        if (montoRetiro <= saldo) {
            saldo -= montoRetiro;
        } else {
            System.out.println("No hay saldo suficiente para retirar.");
        }
    }

    // Método para mostrar resultados
    public void mostrarInformacion() {
        System.out.println("=== DATOS DEL CLIENTE ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Número de Cuenta: " + numeroCuenta);
        System.out.println("Saldo Actual: $" + saldo);
    }
}
