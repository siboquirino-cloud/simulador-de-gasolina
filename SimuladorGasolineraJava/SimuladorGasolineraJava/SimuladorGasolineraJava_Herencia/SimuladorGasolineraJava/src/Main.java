// Programa principal para probar el simulador de gasolinera
public class Main {
    public static void main(String[] args) {
        // Se crea un objeto de la clase derivada ClienteFrecuente.
        ClienteFrecuente cliente1 = new ClienteFrecuente(
                "Carlos Ramirez", "Tarjeta", 1001, 250);

        // Se crea una carga de gasolina
        BombaGasolina carga1 = new BombaGasolina("Magna", 23.50, 35.0);

        // Se crea el ticket usando el cliente y la carga
        TicketGasolina ticket1 = new TicketGasolina(cliente1, carga1);

        // Se aplica una promocion del 5 por ciento
        ticket1.aplicarPromocion(5);

        // Se prueba el método exclusivo de ClienteFrecuente.
        cliente1.acumularPuntos(35);

        // Se imprime el ticket final
        ticket1.imprimirTicket();

        // Se crea un objeto de la clase derivada ClienteEmpresa.
        ClienteEmpresa cliente2 = new ClienteEmpresa(
                "Ana Lopez", "Transferencia", "Transportes del Norte", "TNO260628AB1");
        BombaGasolina carga2 = new BombaGasolina("Premium", 25.80, 20.0);
        TicketGasolina ticket2 = new TicketGasolina(cliente2, carga2);

        ticket2.imprimirTicket();

        // Se prueba el método exclusivo de ClienteEmpresa.
        cliente2.solicitarFactura();

        // Polimorfismo: una referencia de la clase base guarda una subclase.
        Cliente clientePolimorfico = cliente1;
        System.out.println("\nPrueba polimorfica del cliente:");
        clientePolimorfico.mostrarDatos();
    }
}
