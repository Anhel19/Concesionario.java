import java.util.ArrayList;
import java.util.List;

public class Empleado {
    private String nif;
    private String nombre;
    private String apellido1;
    private String apellido2;
    private String direccion;
    private String telefono;
    private String email;
    private double sueldo;

    // Lista de ventas realizadas
    private List<Coche> cochesVendidos = new ArrayList<>();

    public Empleado(String nif, String nombre, String apellido1,
                    String apellido2, String telefono, String email, double sueldo) {
        this.nif = nif;
        this.nombre = nombre;
        this.apellido1 = apellido1;
        this.apellido2 = apellido2;
        this.telefono = telefono;
        this.email = email;
        this.sueldo = sueldo;
    }

    public void venderCoche(Cliente cliente, Coche coche) {
        cochesVendidos.add(coche);
        System.out.println("Empleado " + nombre + " ha vendido el coche "
                + coche.getDatos() + " al cliente " + cliente.getNombre());
    }

    public String getDatos() {
        return nif + " - " + nombre + " " + apellido1;
    }

    public String getNombre() { return nombre; }
}

