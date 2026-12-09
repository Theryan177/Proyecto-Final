package cafepedido;


// Alimento hereda de Producto 
public class Alimento extends Producto {
    // Atributos del alimento
    private boolean caliente;
    private double costoExtra;

    // Constructor valida primero los campos base en Producto y luego los del alimento
    public Alimento(String id, String nombre, double precioBase, boolean caliente, double costoExtra) {
        super(id, nombre, precioBase);

        // Evita precios extras negativos
        if (costoExtra < 0) {
            throw new IllegalArgumentException("El costo extra no puede ser negativo.");
        }

        this.caliente = caliente;
        this.costoExtra = costoExtra;
    }

    // Devuelve true si el alimento se sirve caliente o false si va a temperatura ambiente
    public boolean isCaliente() {
        return caliente;
    }

    // Devuelve el monto del extra para este alimento
    public double getCostoExtra() {
        return costoExtra;
    }

    // Indica que el alimento admite extra
    @Override
    public boolean admiteExtra() {
        return true;
    }

    // Devuelve el texto descriptivo del extra 
    @Override
    public String detalleExtra(boolean extra) {
        if (extra) {
            return "Con extra (+$" + costoExtra + ")";
        }
        return "Sin extra";
    }

    // Calcula el total del alimento con o sin extra según la cantidad
    @Override
    public double calcularTotal(int cant, boolean extra) {
        double unitario = getPrecioBase();
        if (extra) {
            unitario = unitario + costoExtra;
        }
        return unitario * cant;
    }

    // Valida el límite de 1 a 15 alimentos por preparación o lanza CantidadInvalidaEx
    @Override
    public void preparar(int cant, boolean extra) throws CantidadInvalidaEx {
        if (cant <= 0 || cant > 15) {
            throw new CantidadInvalidaEx("Cantidad de alimentos inválida: " + cant + " (debe ser de 1 a 15).");
        }
        // Operador para elegir el texto según si es caliente o no
        String tempTexto = caliente ? "Caliente" : "A temperatura ambiente";
        System.out.println("Preparando " + cant + " " + getNombre() + " (" + tempTexto + ") - " + detalleExtra(extra));
    }

    // Ejecuta la preparación, registra las unidades vendidas y retorna el total
    @Override
    public double entregar(int cant, boolean extra) throws CantidadInvalidaEx {
        preparar(cant, extra);
        sumarVendidos(cant);
        double total = calcularTotal(cant, extra);
        System.out.println("Entregado: " + getNombre() + " x" + cant + " | Total: $" + total);
        return total;
    }

    // Agrega temperatura y costo extra a la ficha 
    @Override
    public String ficha() {
        String tempTexto = caliente ? "Caliente" : "Ambiente";
        return super.ficha() + " | " + tempTexto + " | Extra: $" + costoExtra;
    }
}