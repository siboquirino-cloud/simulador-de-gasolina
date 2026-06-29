// Programa principal para probar el simulador de gasolinera
public class Main {
    public static void main(String[] args) {
        // Se crea un cliente
        Cliente cliente1 = new Cliente("Carlos Ramirez", "Tarjeta");

        // Se crea una carga de gasolina
        BombaGasolina carga1 = new BombaGasolina("Magna", 23.50, 35.0);

        // Se crea el ticket usando el cliente y la carga
        TicketGasolina ticket1 = new TicketGasolina(cliente1, carga1);

        // Se aplica una promocion del 5 por ciento
        ticket1.aplicarPromocion(5);

        // Se imprime el ticket final
        ticket1.imprimirTicket();

        // Otra prueba rapida con otro cliente
        Cliente cliente2 = new Cliente("Ana Lopez", "Efectivo");
        BombaGasolina carga2 = new BombaGasolina("Premium", 25.80, 20.0);
        TicketGasolina ticket2 = new TicketGasolina(cliente2, carga2);

        ticket2.imprimirTicket();
    }
}
