package modelo;


/**
 * Cabaña: incluye zona y capacidad de personas.
 * Aplica descuento por estancias largas y recargo por zonas premium.
 */
public class Cabana extends Alojamiento {

    private String zona;
    private int capacidadPersonas;

    public Cabana(String codigo, String nombre, String ubicacion, double precioPorNoche, String zona, int capacidadPersonas) {
        super(codigo, nombre, ubicacion, precioPorNoche);
        this.zona = zona;
        this.capacidadPersonas = capacidadPersonas;
    }

    @Override
    public double calcularCostoEstadia(int dias) {
        double subtotal = precioPorNoche * dias;
        // Descuento del 5% si la capacidad es mayor a 4 (grupo)
        if (capacidadPersonas > 4) subtotal *= 0.95;
        // Recargo si la zona es "premium" (string comparado ignorando mayúsculas)
        if ("premium".equalsIgnoreCase(zona)) subtotal += subtotal * 0.15;
        return subtotal;
    }

    @Override
    public String toCSV() {
        // Tipo,codigo,nombre,ubicacion,precio,zona,capacidad
        return String.format("Cabana,%s,%s,%s,%.2f,%s,%d",
                codigo, nombre, ubicacion, precioPorNoche, zona, capacidadPersonas);
    }

    @Override
    public String mostrarInfo() {
        return String.format("Cabaña %s - %s (Zona: %s, Capacidad: %d) - %s - $%.2f/noche",
                codigo, nombre, zona, capacidadPersonas, ubicacion, precioPorNoche);
    }
}
