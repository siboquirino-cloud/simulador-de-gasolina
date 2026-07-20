// Clase para hacer el ticket final de la carga
public class TicketGasolina {
    // Esta referencia de la clase base también acepta objetos de sus subclases.
    private Cliente cliente;
    private BombaGasolina bomba;
    private double descuento;

    // El parámetro Cliente permite usar Cliente, ClienteFrecuente o ClienteEmpresa.
    public TicketGasolina(Cliente cliente, BombaGasolina bomba) {
        this.cliente = cliente;
        this.bomba = bomba;
        this.descuento = 0;
    }

    // Aplica un descuento sencillo en porcentaje
    public void aplicarPromocion(double porcentaje) {
        if (porcentaje > 0 && porcentaje <= 100) {
            descuento = porcentaje;
            System.out.println("Promocion aplicada: " + descuento + "%");
        } else {
            System.out.println("No se pudo aplicar la promocion.");
        }
    }

    // Calcula lo que se debe pagar ya con descuento
    public double calcularTotal() {
        double subtotal = bomba.calcularSubtotal();
        double cantidadDescuento = subtotal * (descuento / 100);
        return subtotal - cantidadDescuento;
    }

    // Imprime el ticket en consola
    public void imprimirTicket() {
        double subtotal = bomba.calcularSubtotal();
        double total = calcularTotal();

        System.out.println("\n===== TICKET GASOLINERA =====");
        // Se ejecuta la versión de mostrarDatos correspondiente al tipo real
        // del objeto, lo cual demuestra sobrescritura y polimorfismo.
        cliente.mostrarDatos();
        bomba.mostrarCarga();
        System.out.printf("Subtotal: $%.2f%n", subtotal);
        System.out.println("Descuento: " + descuento + "%");
        System.out.printf("Total a pagar: $%.2f%n", total);
        System.out.println("=============================");
    }
}
