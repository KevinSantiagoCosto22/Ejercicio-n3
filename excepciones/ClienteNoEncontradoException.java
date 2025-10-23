package excepciones;

/**
 * Excepción lanzada cuando no se encuentra el cliente al crear una reserva.
 */
public class ClienteNoEncontradoException extends Exception {
    public ClienteNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
