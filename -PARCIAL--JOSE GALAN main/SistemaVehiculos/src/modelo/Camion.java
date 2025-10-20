package modelo;

public class Camion extends Vehiculo {
    private double capacidadCarga;

    public Camion(String fabricante, String referencia, double velocidadMaxima, double capacidadCarga) {
        super(fabricante, referencia, velocidadMaxima);
        this.capacidadCarga = capacidadCarga;
    }

    @Override
    public String detalleVehiculo() {
        return super.detalleVehiculo() + ", Capacidad de carga: " + capacidadCarga + " toneladas";
    }
}
