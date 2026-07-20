// Clase derivada para representar a un cliente que solicita datos empresariales.
// Reutiliza los atributos y métodos accesibles definidos en Cliente.
public class ClienteEmpresa extends Cliente {
    private String nombreEmpresa;
    private String rfc;

    // super() inicializa la parte del objeto que pertenece a Cliente.
    public ClienteEmpresa(String nombre, String tipoPago,
                          String nombreEmpresa, String rfc) {
        super(nombre, tipoPago);
        this.nombreEmpresa = nombreEmpresa;
        this.rfc = rfc;
    }

    // Sobrescritura para extender los datos que aparecen en el ticket.
    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Tipo de cliente: Empresa");
        System.out.println("Empresa: " + nombreEmpresa);
        System.out.println("RFC: " + rfc);
    }

    // Método exclusivo de ClienteEmpresa.
    public void solicitarFactura() {
        System.out.println("Factura solicitada para " + nombreEmpresa
                + " con RFC " + rfc + ".");
    }
}
