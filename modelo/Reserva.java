package modelo;


import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Reserva compuesta por Cliente y Alojamiento, con fechas y total.
 */
public class Reserva {
    private String idReserva;
    private Cliente cliente;
    private Alojamiento alojamiento;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalida;
    private double totalReserva;

    public Reserva(String idReserva, Cliente cliente, Alojamiento alojamiento, LocalDate fechaEntrada, LocalDate fechaSalida) {
        this.idReserva = idReserva;
        this.cliente = cliente;
        this.alojamiento = alojamiento;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.totalReserva = 0.0;
    }

    /** Calcula días entre entrada y salida (enteros). */
    public long calcularDias() {
        return ChronoUnit.DAYS.between(fechaEntrada, fechaSalida);
    }

    /** Calcula el total usando el método polimórfico del alojamiento. */
    public double calcularTotal() {
        int dias = (int) calcularDias();
        if (dias <= 0) return 0.0;
        totalReserva = alojamiento.calcularCostoEstadia(dias);
        return totalReserva;
    }

    public String getIdReserva() { return idReserva; }
    public Cliente getCliente() { return cliente; }
    public Alojamiento getAlojamiento() { return alojamiento; }
    public LocalDate getFechaEntrada() { return fechaEntrada; }
    public LocalDate getFechaSalida() { return fechaSalida; }
    public double getTotalReserva() { return totalReserva; }

    public String toCSV() {
        // idReserva, clienteId, alojamientoCodigo, fechaEntrada, fechaSalida, total
        return String.format("%s,%s,%s,%s,%s,%.2f",
                idReserva, cliente.getId(), alojamiento.getCodigo(),
                fechaEntrada.toString(), fechaSalida.toString(), totalReserva);
    }

    @Override
    public String toString() {
        return String.format("Reserva %s - Cliente: %s - Alojamiento: %s - %s to %s - Total: $%.2f",
                idReserva, cliente.getNombre(), alojamiento.getCodigo(),
                fechaEntrada.toString(), fechaSalida.toString(), totalReserva);
    }
}
