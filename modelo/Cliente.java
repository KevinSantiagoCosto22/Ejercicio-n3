package modelo;


import java.io.Serializable;

/**
 * Representa un cliente del sistema.
 */
public class Cliente implements Serializable {
    private String id;
    private String nombre;
    private String email;

    public Cliente(String id, String nombre, String email) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }

    public String mostrarInfo() {
        return String.format("%s - %s (%s)", id, nombre, email);
    }

    public String toCSV() {
        return String.format("%s,%s,%s", id, nombre, email);
    }

    @Override
    public String toString() {
        return mostrarInfo();
    }
}
