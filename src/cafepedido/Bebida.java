package cafepedido;


// Bebida hereda de Producto e implementa Preparable y Personalizable a través de Producto
public class Bebida extends Producto {
    // Atributos de Bebida
    private String tamano;
    private double costoExtra;

    // Constructor: recibe datos generales y datos de la bebida
    public Bebida(String id, String nombre, double precioBase, String tamano, double costoExtra) {
        // Llama constructor de Producto para validar id, nombre y precioBase
        super(id, nombre, precioBase);

        // Valida que el tamaño no venga vacío ni solo con espacios en blanco
        if (tamano == null || tamano.isBlank()) {
            throw new IllegalArgumentException("El tamaño de la bebida no puede ir vacío.");
        }
        // Valida que el costo extra no sea negativo (0 sí se permite si no cobra extra)
        if (costoExtra < 0) {
            throw new IllegalArgumentException("El costo extra no puede ser negativo.");
        }

        // Guarda el tamaño sin espacios
        this.tamano = tamano.trim();
        this.costoExtra = costoExtra;
    }

    // Devuelve el tamaño de la bebida
    public String getTamano() {
        return tamano;
    }

    // Devuelve cuánto cuesta el extra de esta bebida
    public double getCostoExtra() {
        return costoExtra;
    }

    // Indica que una bebida sí acepta extra (método de la interfaz Personalizable)
    @Override
    public boolean admiteExtra() {
        return true;
    }

    // texto del extra 
    @Override
    public String detalleExtra(boolean extra) {
        if (extra) {
            return "Con extra (+$" + costoExtra + ")";
        }
        return "Sin extra";
    }

    // Calcula el total según cantidad y si lleva extra 
    @Override
    public double calcularTotal(int cant, boolean extra) {
        double unitario = getPrecioBase();
        // Si el cliente pidió extra, suma el costoExtra al precio unitario
        if (extra) {
            unitario = unitario + costoExtra;
        }
        // Multiplica el precio unitario por la cantidad 
        return unitario * cant;
    }

    // Prepara la bebida o lanza CantidadInvalidaEx si la cantidad está fuera del rango (1 a 20)
    @Override
    public void preparar(int cant, boolean extra) throws CantidadInvalidaEx {
        if (cant <= 0 || cant > 20) {
            throw new CantidadInvalidaEx("Cantidad de bebidas inválida: " + cant + " (debe ser de 1 a 20).");
        }
        System.out.println("Preparando " + cant + " " + getNombre() + " (" + tamano + ") - " + detalleExtra(extra));
    }

    // Junta y ordena preparar, sumar vendidos y calcular/mostrar el total a cobrar
    @Override
    public double entregar(int cant, boolean extra) throws CantidadInvalidaEx {
        preparar(cant, extra);
        sumarVendidos(cant);
        double total = calcularTotal(cant, extra);
        System.out.println("Entregado: " + getNombre() + " x" + cant + " | Total: $" + total);
        return total;
    }

    // Amplía la ficha de Producto agregando tamaño y costo extra 
    @Override
    public String ficha() {
        return super.ficha() + " | Tamaño: " + tamano + " | Extra: $" + costoExtra;
    }
}