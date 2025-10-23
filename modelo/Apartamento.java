package modelo;


/**
 * Apartamento: incluye número de habitaciones y si tiene parqueadero.
 * Aplica descuento si tiene más de 2 habitaciones y recargo por parqueadero opcional.
 */
public class Apartamento extends Alojamiento {

    private int numHabitaciones;
    private boolean tieneParqueadero;

    public Apartamento(String codigo, String nombre, String ubicacion, double precioPorNoche, int numHabitaciones, boolean tieneParqueadero) {
        super(codigo, nombre, ubicacion, precioPorNoche);
        this.numHabitaciones = numHabitaciones;
        this.tieneParqueadero = tieneParqueadero;
    }

    @Override
    public double calcularCostoEstadia(int dias) {
        double subtotal = precioPorNoche * dias;
        // Descuento del 10% si tiene más de 2 habitaciones (oferta por familia)
        if (numHabitaciones > 2) {
            subtotal *= 0.90;
        }
        // Si tiene parqueadero se aplica un recargo fijo de 5% sobre el subtotal
        if (tieneParqueadero) {
            subtotal += subtotal * 0.05;
        }
        return subtotal;
    }

    @Override
    public String toCSV() {
        // Tipo, codigo, nombre, ubicacion, precio, numHabitaciones, parqueadero
        return String.format("Apartamento,%s,%s,%s,%.2f,%d,%b",
                codigo, nombre, ubicacion, precioPorNoche, numHabitaciones, tieneParqueadero);
    }

    @Override
    public String mostrarInfo() {
        return String.format("Apto %s - %s (%d hab) - %s - $%.2f/noche - Parqueadero: %s",
                codigo, nombre, numHabitaciones, ubicacion, precioPorNoche, tieneParqueadero ? "Sí" : "No");
    }
}
