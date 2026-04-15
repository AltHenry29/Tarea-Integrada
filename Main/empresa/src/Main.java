public class Main {
    public static void main(String[] args) {

        // Datos de prueba (como pide el PDF)
        Vendedor vendedor = new Vendedor(
                "Andrea López",
                "Tecnología",
                2850.75,
                8,
                92
        );

        // Mostrar resultados
        vendedor.mostrarResultado();
    }
}