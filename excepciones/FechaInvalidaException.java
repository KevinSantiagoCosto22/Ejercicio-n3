package excepciones;

/**
 * Excepción lanzada cuando la fecha de salida es anterior o igual a la entrada.
 */
public class FechaInvalidaException extends Exception {
    public FechaInvalidaException(String mensaje) {
        super(mensaje);
    }
}
