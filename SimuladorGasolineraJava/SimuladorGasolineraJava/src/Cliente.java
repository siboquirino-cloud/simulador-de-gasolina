// Clase para guardar los datos basicos del cliente
public class Cliente {
    private String nombre;
    private String tipoPago;

    // Constructor de la clase Cliente
    public Cliente(String nombre, String tipoPago) {
        this.nombre = nombre;
        this.tipoPago = tipoPago;
    }

    // Muestra los datos del cliente en el ticket
    public void mostrarDatos() {
        System.out.println("Cliente: " + nombre);
        System.out.println("Forma de pago: " + tipoPago);
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipoPago() {
        return tipoPago;
    }
}
