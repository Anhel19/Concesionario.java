public class Coche {
    private String marca;
    private String modelo;
    private String tipoVehiculo;
    private String matricula;

    public Coche(String marca, String modelo, String tipoVehiculo, String matricula) {
        this.marca = marca;
        this.modelo = modelo;
        this.tipoVehiculo = tipoVehiculo;
        this.matricula = matricula;
    }

    public String getDatos() {
        return marca + " " + modelo + " (" + tipoVehiculo + ") - " + matricula;
    }

    // Getters y Setters
    public String getMarca() { return marca; }
    public String getMatricula() { return matricula; }
}
