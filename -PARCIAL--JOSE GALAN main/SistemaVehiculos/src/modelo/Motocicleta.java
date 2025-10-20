package modelo;

public class Motocicleta extends Vehiculo {
    private String tipoManubrio;

    public Motocicleta(String fabricante, String referencia, double velocidadMaxima, String tipoManubrio) {
        super(fabricante, referencia, velocidadMaxima);
        this.tipoManubrio = tipoManubrio;
    }

    @Override
    public String detalleVehiculo() {
        return super.detalleVehiculo() + ", Tipo de Manubrio: " + tipoManubrio;
    }
}
