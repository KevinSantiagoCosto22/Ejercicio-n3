package vista;

import controlador.ControladorStayNow;
import modelo.*;
import excepciones.*;
import java.time.LocalDate;
import java.util.Scanner;

/**
 * Interfaz de consola para la aplicación StayNow.
 */
public class AppStayNow {

    public static void main(String[] args) {
        ControladorStayNow ctrl = new ControladorStayNow();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- STAYNOW ---");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Registrar alojamiento");
            System.out.println("3. Crear reserva");
            System.out.println("4. Mostrar alojamientos");
            System.out.println("5. Mostrar clientes");
            System.out.println("6. Mostrar reservas");
            System.out.println("7. Registrar pago");
            System.out.println("8. Guardar datos CSV");
            System.out.println("9. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            try {
                switch (opcion) {
                    case 1 -> {
                        System.out.print("ID cliente: ");
                        String id = sc.nextLine();
                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine();
                        System.out.print("Email: ");
                        String email = sc.nextLine();
                        ctrl.registrarCliente(new Cliente(id, nombre, email));
                        System.out.println("Cliente registrado.");
                    }
                    case 2 -> {
                        System.out.print("Tipo (Hotel/Apartamento/Cabana): ");
                        String tipo = sc.nextLine().trim();
                        System.out.print("Código: ");
                        String codigo = sc.nextLine();
                        System.out.print("Nombre: ");
                        String nombre = sc.nextLine();
                        System.out.print("Ubicación: ");
                        String ubic = sc.nextLine();
                        System.out.print("Precio por noche: ");
                        double precio = Double.parseDouble(sc.nextLine());

                        switch (tipo.toLowerCase()) {
                            case "hotel" -> {
                                System.out.print("Estrellas (int): ");
                                int est = Integer.parseInt(sc.nextLine());
                                System.out.print("Desayuno (true/false): ");
                                boolean d = Boolean.parseBoolean(sc.nextLine());
                                ctrl.registrarAlojamiento(new Hotel(codigo, nombre, ubic, precio, est, d));
                            }
                            case "apartamento" -> {
                                System.out.print("Número de habitaciones: ");
                                int nh = Integer.parseInt(sc.nextLine());
                                System.out.print("Tiene parqueadero (true/false): ");
                                boolean p = Boolean.parseBoolean(sc.nextLine());
                                ctrl.registrarAlojamiento(new Apartamento(codigo, nombre, ubic, precio, nh, p));
                            }
                            case "cabana", "cabaña" -> {
                                System.out.print("Zona (ej: premium/normal): ");
                                String zona = sc.nextLine();
                                System.out.print("Capacidad personas: ");
                                int cap = Integer.parseInt(sc.nextLine());
                                ctrl.registrarAlojamiento(new Cabana(codigo, nombre, ubic, precio, zona, cap));
                            }
                            default -> System.out.println("Tipo inválido.");
                        }
                        System.out.println("Alojamiento registrado.");
                    }
                    case 3 -> {
                        System.out.print("ID cliente: ");
                        String clienteId = sc.nextLine();
                        System.out.print("Código alojamiento: ");
                        String codigoAloj = sc.nextLine();
                        System.out.print("Fecha entrada (YYYY-MM-DD): ");
                        LocalDate entrada = LocalDate.parse(sc.nextLine());
                        System.out.print("Fecha salida (YYYY-MM-DD): ");
                        LocalDate salida = LocalDate.parse(sc.nextLine());

                        Reserva r = ctrl.crearReserva(clienteId, codigoAloj, entrada, salida);
                        System.out.printf("Reserva creada %s - Total: $%.2f%n", r.getIdReserva(), r.getTotalReserva());
                    }
                    case 4 -> ctrl.listarAlojamientos();
                    case 5 -> ctrl.listarClientes();
                    case 6 -> ctrl.listarReservas();
                    case 7 -> {
                        System.out.print("ID pago: ");
                        String idPago = sc.nextLine();
                        System.out.print("Monto: ");
                        double monto = Double.parseDouble(sc.nextLine());
                        System.out.print("Método pago: ");
                        String metodo = sc.nextLine();
                        ctrl.registrarPago(idPago, monto, metodo);
                        System.out.println("Pago registrado.");
                    }
                    case 8 -> {
                        ctrl.guardarDatosCSV();
                        System.out.println("Datos guardados en CSV.");
                    }
                    case 9 -> System.out.println("Saliendo...");
                    default -> System.out.println("Opción inválida.");
                }
            } catch (FechaInvalidaException | ClienteNoEncontradoException e) {
                System.err.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.err.println("Error inesperado: " + e.getMessage());
            }

        } while (opcion != 9);

        sc.close();
    }
}
