// Clase derivada para representar a un cliente que participa en el programa de puntos.
// Hereda el nombre, la forma de pago y los métodos públicos de Cliente.
public class ClienteFrecuente extends Cliente {
    private int numeroSocio;
    private int puntosAcumulados;

    // super() llama al constructor de la clase base Cliente.
    public ClienteFrecuente(String nombre, String tipoPago,
                            int numeroSocio, int puntosAcumulados) {
        super(nombre, tipoPago);
        this.numeroSocio = numeroSocio;
        this.puntosAcumulados = puntosAcumulados;
    }

    // Sobrescribe el método base y reutiliza su implementación mediante super.
    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Tipo de cliente: Frecuente");
        System.out.println("Numero de socio: " + numeroSocio);
        System.out.println("Puntos acumulados: " + puntosAcumulados);
    }

    // Método exclusivo de ClienteFrecuente.
    public void acumularPuntos(int puntos) {
        if (puntos > 0) {
            puntosAcumulados += puntos;
            System.out.println("Se agregaron " + puntos + " puntos a " + getNombre() + ".");
        }
    }
}
