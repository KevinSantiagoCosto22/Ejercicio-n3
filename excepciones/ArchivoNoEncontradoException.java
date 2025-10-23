package excepciones;

import java.io.File;

/**
 * Excepción lanzada cuando un archivo CSV esperado no se encuentra.
 */
public class ArchivoNoEncontradoException extends Exception {
    public ArchivoNoEncontradoException(String mensaje) {
        super(mensaje);
    }

    public ArchivoNoEncontradoException(String mensaje, File f) {
        super(mensaje + ": " + f.getAbsolutePath());
    }
}
