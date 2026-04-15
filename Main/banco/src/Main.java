public class Main {
    public static void main(String[] args) {

        // Crear un cliente
        ClienteBanco cliente = new ClienteBanco("Maria Cajamarca", "22117552286", 150.00);

        // Asignar operaciones
        cliente.setMontoDeposito(50);
        cliente.calcularDeposito();

        cliente.setMontoRetiro(30);
        cliente.calcularRetiro();

        // Mostrar en consola
        cliente.mostrarInformacion();
    }
}