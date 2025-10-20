package modelo;

public class Vehiculo {
    protected String fabricante;
    protected String referencia;
    protected double velocidadMaxima;

    public Vehiculo(String fabricante, String referencia, double velocidadMaxima) {
        this.fabricante = fabricante;
        this.referencia = referencia;
        this.velocidadMaxima = velocidadMaxima;
    }

    public String detalleVehiculo() {
        return "Fabricante: " + fabricante + ", Referencia: " + referencia + ", Velocidad Máx: " + velocidadMaxima + " km/h";
    }
}
