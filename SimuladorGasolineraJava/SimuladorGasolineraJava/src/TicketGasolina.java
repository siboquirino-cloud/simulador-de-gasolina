// Clase para hacer el ticket final de la carga
public class TicketGasolina {
    private Cliente cliente;
    private BombaGasolina bomba;
    private double descuento;

    // Constructor del ticket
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
        cliente.mostrarDatos();
        bomba.mostrarCarga();
        System.out.printf("Subtotal: $%.2f%n", subtotal);
        System.out.println("Descuento: " + descuento + "%");
        System.out.printf("Total a pagar: $%.2f%n", total);
        System.out.println("=============================");
    }
}
