package controlador;

import modelo.*;
import excepciones.*;
import java.io.*;
import java.time.LocalDate;
import java.util.*;

/**
 * Controlador principal del sistema StayNow.
 * Mantiene colecciones de clientes, alojamientos, reservas y pagos.
 * Gestiona carga/guardado CSV y operaciones del negocio.
 */
public class ControladorStayNow {

    private List<Cliente> clientes = new ArrayList<>();
    private List<Alojamiento> alojamientos = new ArrayList<>();
    private List<Reserva> reservas = new ArrayList<>();
    private List<Pago> pagos = new ArrayList<>();

    private static final String CSV_CLIENTES = "clientes.csv";
    private static final String CSV_ALOJAMIENTOS = "alojamientos.csv";
    private static final String CSV_RESERVAS = "reservas.csv";

    public ControladorStayNow() {
        cargarDatosCSV();
    }

    /** Carga los 3 CSV (crea con datos por defecto si no existen). */
    public void cargarDatosCSV() {
        cargarClientes();
        cargarAlojamientos();
        cargarReservas();
    }

    private void cargarClientes() {
        File f = new File(CSV_CLIENTES);
        if (!f.exists()) {
            // crear archivo con un cliente por defecto
            try (FileWriter fw = new FileWriter(f)) {
                fw.write("C001,Santiago Costo,santiago@example.com\n");
            } catch (IOException e) { e.printStackTrace(); }
        }
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                if (d.length < 3) continue;
                clientes.add(new Cliente(d[0], d[1], d[2]));
            }
        } catch (IOException e) {
            System.err.println("Error leyendo clientes: " + e.getMessage());
        }
    }

    private void cargarAlojamientos() {
        File f = new File(CSV_ALOJAMIENTOS);
        if (!f.exists()) {
            // crear algunos alojamientos por defecto
            try (FileWriter fw = new FileWriter(f)) {
                fw.write("Hotel,H001,Hotel Central,Bogotá,200.0,4,true\n");
                fw.write("Apartamento,A001,Apto Centro,Medellín,120.0,3,true\n");
                fw.write("Cabana,CB001,Cabaña Lago,Cartagena,150.0,premium,6\n");
            } catch (IOException e) { e.printStackTrace(); }
        }

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                if (d.length < 1) continue;
                String tipo = d[0];
                switch (tipo) {
                    case "Hotel":
                        // Hotel,codigo,nombre,ubicacion,precio,estrellas,desayuno
                        alojamientos.add(new Hotel(d[1], d[2], d[3], Double.parseDouble(d[4]), Integer.parseInt(d[5]), Boolean.parseBoolean(d[6])));
                        break;
                    case "Apartamento":
                        // Apartamento,codigo,nombre,ubicacion,precio,numHabitaciones,parqueadero
                        alojamientos.add(new Apartamento(d[1], d[2], d[3], Double.parseDouble(d[4]), Integer.parseInt(d[5]), Boolean.parseBoolean(d[6])));
                        break;
                    case "Cabana":
                        // Cabana,codigo,nombre,ubicacion,precio,zona,capacidad
                        alojamientos.add(new Cabana(d[1], d[2], d[3], Double.parseDouble(d[4]), d[5], Integer.parseInt(d[6])));
                        break;
                    default:
                        System.err.println("Tipo de alojamiento desconocido en CSV: " + tipo);
                }
            }
        } catch (IOException e) {
            System.err.println("Error leyendo alojamientos: " + e.getMessage());
        }
    }

    private void cargarReservas() {
        File f = new File(CSV_RESERVAS);
        if (!f.exists()) return; // no hay reservas aún
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                if (d.length < 6) continue;
                // idReserva, clienteId, alojamientoCodigo, fechaEntrada, fechaSalida, total
                String id = d[0];
                String clienteId = d[1];
                String codigoAloj = d[2];
                LocalDate entrada = LocalDate.parse(d[3]);
                LocalDate salida = LocalDate.parse(d[4]);
                double total = Double.parseDouble(d[5]);

                // buscar cliente y alojamiento
                Cliente cl = clientes.stream().filter(c -> c.getId().equals(clienteId)).findFirst().orElse(null);
                Alojamiento al = alojamientos.stream().filter(a -> a.getCodigo().equals(codigoAloj)).findFirst().orElse(null);

                if (cl != null && al != null) {
                    Reserva r = new Reserva(id, cl, al, entrada, salida);
                    r.calcularTotal(); // recalcula y setea totalReserva
                    reservas.add(r);
                }
            }
        } catch (IOException e) {
            System.err.println("Error leyendo reservas: " + e.getMessage());
        }
    }

    /** Registra un cliente y lo guarda en CSV. */
    public void registrarCliente(Cliente c) {
        clientes.add(c);
        try (FileWriter fw = new FileWriter(CSV_CLIENTES, true)) {
            fw.write(c.toCSV() + "\n");
        } catch (IOException e) {
            System.err.println("Error guardando cliente: " + e.getMessage());
        }
    }

    /** Registra un alojamiento y lo guarda en CSV. */
    public void registrarAlojamiento(Alojamiento a) {
        alojamientos.add(a);
        try (FileWriter fw = new FileWriter(CSV_ALOJAMIENTOS, true)) {
            fw.write(a.toCSV() + "\n");
        } catch (IOException e) {
            System.err.println("Error guardando alojamiento: " + e.getMessage());
        }
    }

    /**
     * Crea una reserva: valida cliente, fechas y calcula total.
     * @throws ClienteNoEncontradoException si no existe el cliente
     * @throws FechaInvalidaException si la fecha de salida es anterior o igual a la entrada
     */
    public Reserva crearReserva(String clienteId, String codigoAlojamiento, LocalDate entrada, LocalDate salida)
            throws ClienteNoEncontradoException, FechaInvalidaException {

        Cliente cl = clientes.stream().filter(c -> c.getId().equals(clienteId)).findFirst()
                .orElseThrow(() -> new ClienteNoEncontradoException("Cliente no encontrado: " + clienteId));

        Alojamiento al = alojamientos.stream().filter(a -> a.getCodigo().equals(codigoAlojamiento)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Alojamiento no encontrado: " + codigoAlojamiento));

        if (!salida.isAfter(entrada)) {
            throw new FechaInvalidaException("La fecha de salida debe ser posterior a la fecha de entrada");
        }

        String idReserva = "R" + (reservas.size() + 1);
        Reserva r = new Reserva(idReserva, cl, al, entrada, salida);
        double total = r.calcularTotal(); // calcula y setea total
        reservas.add(r);

        // guardar en CSV
        try (FileWriter fw = new FileWriter(CSV_RESERVAS, true)) {
            fw.write(r.toCSV() + "\n");
        } catch (IOException e) {
            System.err.println("Error guardando reserva: " + e.getMessage());
        }

        return r;
    }

    /** Registra un pago (simple) y lo añade a la lista. */
    public Pago registrarPago(String idPago, double monto, String metodo) {
        Pago p = new Pago(idPago, monto, metodo);
        pagos.add(p);
        // Nota: no hay requerimiento de persistir pagos, pero se podría añadir si se desea.
        return p;
    }

    /** Guarda los datos actuales sobrescribiendo los CSV (útil para sincronizar cambios). */
    public void guardarDatosCSV() {
        // Guardar clientes
        try (FileWriter fw = new FileWriter(CSV_CLIENTES)) {
            for (Cliente c : clientes) fw.write(c.toCSV() + "\n");
        } catch (IOException e) { System.err.println("Error guardando clientes: " + e.getMessage()); }

        // Guardar alojamientos
        try (FileWriter fw = new FileWriter(CSV_ALOJAMIENTOS)) {
            for (Alojamiento a : alojamientos) fw.write(a.toCSV() + "\n");
        } catch (IOException e) { System.err.println("Error guardando alojamientos: " + e.getMessage()); }

        // Guardar reservas
        try (FileWriter fw = new FileWriter(CSV_RESERVAS)) {
            for (Reserva r : reservas) fw.write(r.toCSV() + "\n");
        } catch (IOException e) { System.err.println("Error guardando reservas: " + e.getMessage()); }
    }

    // Listados para la vista
    public void listarClientes() { clientes.forEach(System.out::println); }
    public void listarAlojamientos() { alojamientos.forEach(a -> System.out.println(a.mostrarInfo())); }
    public void listarReservas() { reservas.forEach(System.out::println); }

    // Getters (si se necesitan fuera)
    public List<Cliente> getClientes() { return clientes; }
    public List<Alojamiento> getAlojamientos() { return alojamientos; }
    public List<Reserva> getReservas() { return reservas; }
    public List<Pago> getPagos() { return pagos; }
}
