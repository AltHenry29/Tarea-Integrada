public class Vendedor {

    // Atributos
    public String nombre;
    public String area;

    private double montoVendido;
    private double porcentajeComision;
    private double cumplimientoMeta;

    // Constructor
    public Vendedor(String nombre, String area, double montoVendido, double porcentajeComision, double cumplimientoMeta) {
        this.nombre = nombre;
        this.area = area;
        setMontoVendido(montoVendido);
        setPorcentajeComision(porcentajeComision);
        setCumplimientoMeta(cumplimientoMeta);
    }

    // Getters y Setters con validación
    public double getMontoVendido() {
        return montoVendido;
    }

    public void setMontoVendido(double montoVendido) {
        if (montoVendido > 0) {
            this.montoVendido = montoVendido;
        }
    }

    public double getPorcentajeComision() {
        return porcentajeComision;
    }

    public void setPorcentajeComision(double porcentajeComision) {
        if (porcentajeComision > 0) {
            this.porcentajeComision = porcentajeComision;
        }
    }

    public double getCumplimientoMeta() {
        return cumplimientoMeta;
    }

    public void setCumplimientoMeta(double cumplimientoMeta) {
        if (cumplimientoMeta >= 0) {
            this.cumplimientoMeta = cumplimientoMeta;
        }
    }

    // Métodos de cálculo
    public double calcularComision() {
        return montoVendido * (porcentajeComision / 100);
    }

    public double calcularIngresoTotal() {
        return montoVendido + calcularComision();
    }

    public String obtenerEstadoCumplimiento() {
        if (cumplimientoMeta >= 90) {
            return "Excelente";
        } else if (cumplimientoMeta >= 70) {
            return "Aceptable";
        } else {
            return "Bajo";
        }
    }

    public String obtenerMensajeDesempeno() {
        String estado = obtenerEstadoCumplimiento();

        if (estado.equals("Excelente")) {
            return "Vendedor con desempeño sobresaliente";
        } else if (estado.equals("Aceptable")) {
            return "Vendedor con desempeño aceptable";
        } else {
            return "Se requiere seguimiento comercial";
        }
    }

    // Método para mostrar resultados
    public void mostrarResultado() {
        System.out.println("=== REPORTE DE VENTA ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Área: " + area);
        System.out.println("Monto vendido: $" + montoVendido);
        System.out.println("Comisión: $" + calcularComision());
        System.out.println("Ingreso total: $" + calcularIngresoTotal());
        System.out.println("Cumplimiento: " + cumplimientoMeta + "%");
        System.out.println("Estado: " + obtenerEstadoCumplimiento());
        System.out.println("Mensaje: " + obtenerMensajeDesempeno());
    }
}
