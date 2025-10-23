package modelo;


/**
 * Hotel: tiene estrellas y servicioDesayuno (boolean).
 * El costo aplica recargo por estrellas y adicional por desayuno si aplica.
 */
public class Hotel extends Alojamiento {

    private int estrellas;
    private boolean servicioDesayuno;

    public Hotel(String codigo, String nombre, String ubicacion, double precioPorNoche, int estrellas, boolean servicioDesayuno) {
        super(codigo, nombre, ubicacion, precioPorNoche);
        this.estrellas = estrellas;
        this.servicioDesayuno = servicioDesayuno;
    }

    @Override
    public double calcularCostoEstadia(int dias) {
        // Recargo por estrellas: 2% por estrella sobre el precio base
        double recargoEstrellas = precioPorNoche * (0.02 * estrellas);
        double precioConEstrellas = precioPorNoche + recargoEstrellas;
        double total = precioConEstrellas * dias;
        // Si incluye desayuno, recargo fijo del 10% sobre el subtotal
        if (servicioDesayuno) {
            total += total * 0.10;
        }
        return total;
    }

    @Override
    public String toCSV() {
        // Tipo, codigo, nombre, ubicacion, precio, estrellas, desayuno
        return String.format("Hotel,%s,%s,%s,%.2f,%d,%b",
                codigo, nombre, ubicacion, precioPorNoche, estrellas, servicioDesayuno);
    }

    @Override
    public String mostrarInfo() {
        return String.format("Hotel %s - %s (%d★) - %s - $%.2f/noche - Desayuno: %s",
                codigo, nombre, estrellas, ubicacion, precioPorNoche, servicioDesayuno ? "Sí" : "No");
    }
}
