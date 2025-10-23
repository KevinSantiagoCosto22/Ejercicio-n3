package modelo;


import java.time.LocalDateTime;

/**
 * Clase Pago que registra un pago asociado a una reserva.
 */
public class Pago {
    private String idPago;
    private double monto;
    private String metodoPago;
    private LocalDateTime fechaPago;

    public Pago(String idPago, double monto, String metodoPago) {
        this.idPago = idPago;
        this.monto = monto;
        this.metodoPago = metodoPago;
        this.fechaPago = LocalDateTime.now();
    }

    public String getIdPago() { return idPago; }
    public double getMonto() { return monto; }
    public String getMetodoPago() { return metodoPago; }
    public LocalDateTime getFechaPago() { return fechaPago; }

    public String toCSV() {
        return String.format("%s,%.2f,%s,%s", idPago, monto, metodoPago, fechaPago.toString());
    }

    @Override
    public String toString() {
        return String.format("Pago %s - $%.2f - %s - %s", idPago, monto, metodoPago, fechaPago.toString());
    }
}
