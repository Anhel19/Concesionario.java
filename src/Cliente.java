public class Cliente {
    private String nif;
    private String nombre;
    private String apellido1;
    private String apellido2;
    private String direccion;
    private String telefono;
    private String email;

    // Cada cliente solo compra a través de UN empleado
    private Empleado empleadoAsignado;

    public Cliente(String nif, String nombre, String apellido1,
                   String apellido2, String telefono, String email) {
        this.nif = nif;
        this.nombre = nombre;
        this.apellido1 = apellido1;
        this.apellido2 = apellido2;
        this.telefono = telefono;
        this.email = email;
    }

    public void asignarEmpleado(Empleado empleado) {
        this.empleadoAsignado = empleado;
    }

    public void comprarCoche(Coche coche) {
        if (empleadoAsignado != null) {
            empleadoAsignado.venderCoche(this, coche);
        } else {
            System.out.println("Error: el cliente no tiene empleado asignado.");
        }
    }

    public String getDatos() {
        return nif + " - " + nombre + " " + apellido1;
    }

    public String getNombre() { return nombre; }
}
