package modelo;

public class Carro extends Vehiculo {
    private int puertas;

    public Carro(String fabricante, String referencia, double velocidadMaxima, int puertas) {
        super(fabricante, referencia, velocidadMaxima);
        this.puertas = puertas;
    }

    @Override
    public String detalleVehiculo() {
        return super.detalleVehiculo() + ", Puertas: " + puertas;
    }
}
