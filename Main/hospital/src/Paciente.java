public class Paciente {

    // Atributos públicos (información general)
    public String nombre;
    public String tipoSeguro;

    // Atributos privados (datos sensibles)
    private String identificacion;
    private int edad;
    private double costoConsulta;
    private int numeroConsultas;
    private int prioridad;

    // Constructor
    public Paciente(String nombre, String identificacion, String tipoSeguro,
                    int edad, double costoConsulta, int numeroConsultas, int prioridad) {

        this.nombre = nombre;
        this.tipoSeguro = tipoSeguro;
        setIdentificacion(identificacion);
        setEdad(edad);
        setCostoConsulta(costoConsulta);
        setNumeroConsultas(numeroConsultas);
        setPrioridad(prioridad);
    }

    // SETS con validaciones
    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public void setEdad(int edad) {
        if (edad > 0) {
            this.edad = edad;
        }
    }

    public void setCostoConsulta(double costoConsulta) {
        if (costoConsulta > 0) {
            this.costoConsulta = costoConsulta;
        }
    }

    public void setNumeroConsultas(int numeroConsultas) {
        if (numeroConsultas >= 0) {
            this.numeroConsultas = numeroConsultas;
        }
    }

    public void setPrioridad(int prioridad) {
        if (prioridad >= 1 && prioridad <= 5) {
            this.prioridad = prioridad;
        }
    }

    // MÉTODOS DE CÁLCULO

    public double calcularCostoTotal() {
        return costoConsulta * numeroConsultas;
    }

    public double calcularDescuento() {
        double total = calcularCostoTotal();

        switch (tipoSeguro) {
            case "Basico":
                return total * 0.10;
            case "Premium":
                return total * 0.20;
            default:
                return 0;
        }
    }

    public double calcularCostoFinal() {
        return calcularCostoTotal() - calcularDescuento();
    }

    // CLASIFICACIÓN

    public String obtenerClasificacion() {
        if (prioridad >= 4) {
            return "Alta prioridad";
        } else if (prioridad >= 2) {
            return "Prioridad media";
        } else {
            return "Prioridad baja";
        }
    }

    public String obtenerMensaje() {
        if (prioridad >= 4) {
            return "Atención inmediata requerida";
        } else if (prioridad >= 2) {
            return "Seguimiento necesario";
        } else {
            return "Control regular";
        }
    }

    // MOSTRAR RESULTADO

    public void mostrarReporte() {
        System.out.println("=== REPORTE MÉDICO ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("ID: " + identificacion);
        System.out.println("Seguro: " + tipoSeguro);
        System.out.println("Edad: " + edad);

        System.out.println("\n--- Atención ---");
        System.out.println("Consultas: " + numeroConsultas);
        System.out.println("Costo total: " + calcularCostoTotal());
        System.out.println("Descuento: " + calcularDescuento());
        System.out.println("Costo final: " + calcularCostoFinal());

        System.out.println("\n--- Clasificación ---");
        System.out.println("Nivel: " + obtenerClasificacion());
        System.out.println("Mensaje: " + obtenerMensaje());
    }
}
