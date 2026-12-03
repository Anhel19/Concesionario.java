public class Main {
    public static void main(String[] args) {

        // Crear empleado
        Empleado emp = new Empleado("12345678A", "Carlos", "García",
                "López", "600123456", "carlos@concesionario.com", 1800.0);

        // Crear cliente
        Cliente cli = new Cliente("87654321B", "Ana", "Martínez",
                "Ruiz", "611987654", "ana@gmail.com");

        // Asignar empleado al cliente (solo puede comprar a través de uno)
        cli.asignarEmpleado(emp);

        // Crear coche
        Coche coche = new Coche("BYD", "Dolphin", "Hibrido", "4435jkl");

        // El cliente compra el coche
        cli.comprarCoche(coche);
    }
}