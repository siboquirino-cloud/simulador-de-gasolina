// Clase base que guarda los datos comunes de cualquier cliente.
// ClienteFrecuente y ClienteEmpresa heredan de esta clase.
public class Cliente {
    private String nombre;
    private String tipoPago;

    // Constructor de la clase base. Las clases derivadas lo llaman con super().
    public Cliente(String nombre, String tipoPago) {
        this.nombre = nombre;
        this.tipoPago = tipoPago;
    }

    // Método heredable. Las subclases lo sobrescriben para agregar información propia.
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
