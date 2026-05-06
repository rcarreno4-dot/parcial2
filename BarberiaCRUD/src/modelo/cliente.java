package modelo;

public class cliente {
    private int cedula;
    private String nombre;
    private String telefono;
    private String metodoPago;

    public cliente() {}

    public cliente(int cedula, String nombre, String telefono, String metodoPago) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.telefono = telefono;
        this.metodoPago = metodoPago;
    }

    // Getters y Setters
    public int getCedula() { return cedula; }
    public void setCedula(int cedula) { this.cedula = cedula; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getMetodoPago() { return metodoPago; }
    public void setMetodoPago(String metodoPago) { this.metodoPago = metodoPago; }
}