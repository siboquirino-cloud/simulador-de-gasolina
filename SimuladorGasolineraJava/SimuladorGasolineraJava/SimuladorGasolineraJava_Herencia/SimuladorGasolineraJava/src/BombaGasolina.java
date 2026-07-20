// Esta clase simula la bomba donde se carga gasolina
public class BombaGasolina {
    private String tipoGasolina;
    private double precioPorLitro;
    private double litrosCargados;

    // Constructor para crear una carga de gasolina
    public BombaGasolina(String tipoGasolina, double precioPorLitro, double litrosCargados) {
        this.tipoGasolina = tipoGasolina;
        this.precioPorLitro = precioPorLitro;
        this.litrosCargados = litrosCargados;
    }

    // Calcula el costo antes de descuento
    public double calcularSubtotal() {
        return precioPorLitro * litrosCargados;
    }

    // Permite cambiar la cantidad de litros si el cliente carga mas o menos
    public void cambiarLitros(double nuevosLitros) {
        if (nuevosLitros > 0) {
            litrosCargados = nuevosLitros;
            System.out.println("Litros actualizados correctamente.");
        } else {
            System.out.println("La cantidad de litros no es valida.");
        }
    }

    // Muestra datos de la carga
    public void mostrarCarga() {
        System.out.println("Tipo de gasolina: " + tipoGasolina);
        System.out.println("Precio por litro: $" + precioPorLitro);
        System.out.println("Litros cargados: " + litrosCargados);
    }

    public String getTipoGasolina() {
        return tipoGasolina;
    }

    public double getPrecioPorLitro() {
        return precioPorLitro;
    }

    public double getLitrosCargados() {
        return litrosCargados;
    }
}
