package modelo;

import java.io.Serializable;

/**
 * Clase abstracta que representa un alojamiento genérico.
 */
public abstract class Alojamiento implements Serializable {
    protected String codigo;
    protected String nombre;
    protected String ubicacion;
    protected double precioPorNoche;

    public Alojamiento(String codigo, String nombre, String ubicacion, double precioPorNoche) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.precioPorNoche = precioPorNoche;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getUbicacion() { return ubicacion; }
    public double getPrecioPorNoche() { return precioPorNoche; }

    /**
     * Calcula el costo total de la estadía según el tipo de alojamiento.
     * @param dias número de noches
     * @return costo total
     */
    public abstract double calcularCostoEstadia(int dias);

    /** Muestra información legible del alojamiento. */
    public String mostrarInfo() {
        return String.format("%s (%s) - %s - $%.2f/noche", codigo, nombre, ubicacion, precioPorNoche);
    }

    /** Devuelve la representación CSV del alojamiento. */
    public abstract String toCSV();

    @Override
    public String toString() {
        return mostrarInfo();
    }
}
