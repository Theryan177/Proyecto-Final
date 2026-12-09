package cafepedido;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

// Clase encargada de administrar el catálogo, el historial de pedidos y las categorías sin repetir
public class GestorCafe {
    // HashMap: guarda productos por su ID para buscar rápido
    private final Map<String, Producto> catalogo;

    // ArrayList: guarda el historial de líneas de pedido en el orden en que se registran
    private final List<String> historialPedidos;

    // HashSet: guarda etiquetas o categorías únicas (Sin duplicados)
    private final Set<String> categoriasUnicas;

    // Acumulador total de ventas
    private double totalVentas;

    // Constructor: inicializa vacías las colecciones y el total de ventas en 0
    public GestorCafe() {
        this.catalogo = new HashMap<>();
        this.historialPedidos = new ArrayList<>();
        this.categoriasUnicas = new HashSet<>();
        this.totalVentas = 0.0;
    }

    // Agrega un producto al HashMap y registra su tipo en el HashSet de categorías únicas
    public void agregarProducto(Producto producto) {
        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo.");
        }

        // Guarda o reemplaza el producto usando su ID 
        catalogo.put(producto.getId(), producto);

        // instanceof revisa el tipo del objeto para guardar una etiqueta única 
        if (producto instanceof Bebida) {
            categoriasUnicas.add("Bebida");
        } else if (producto instanceof Alimento) {
            categoriasUnicas.add("Alimento");
        } else {
            categoriasUnicas.add("General");
        }
    }

    // Busca un producto por ID si no existe en el HashMap, lanza la excepción 
    public Producto buscarProducto(String id) throws ProductoNoExisteEx {
        if (id == null || id.isBlank()) {
            throw new ProductoNoExisteEx("ID de producto vacío o no válido.");
        }

        String clave = id.trim().toUpperCase();
        Producto encontrado = catalogo.get(clave);

        // Si get() devuelve null, el código no está registrado en el menú
        if (encontrado == null) {
            throw new ProductoNoExisteEx("No existe un producto con el ID: " + clave);
        }

        return encontrado;
    }

    // Procesa un pedido completo: busca producto, valida cantidad/entrega y guarda registro en ArrayList
    public double registrarPedido(String id, int cant, boolean extra)
            throws ProductoNoExisteEx, CantidadInvalidaEx {
        // Primero verifica que el producto exista 
        Producto prod = buscarProducto(id);

        // Si el usuario pidió extra pero el producto no lo admite, avisamos y es false
        boolean aplicarExtra = extra && prod.admiteExtra();

        // Llama a entregar(), que valida cantidad , prepara y suma vendidos
        double subtotal = prod.entregar(cant, aplicarExtra);

        // Suma el subtotal al total general de la cafetería
        totalVentas = totalVentas + subtotal;

        // Arma el resumen del pedido y lo agrega al ArrayList
        String textoExtra = aplicarExtra ? "CON EXTRA" : "SIN EXTRA";
        String registro = "ID: " + prod.getId()
                + " | Producto: " + prod.getNombre()
                + " | Cant: " + cant
                + " | " + textoExtra
                + " | Subtotal: $" + subtotal;
        historialPedidos.add(registro);

        return subtotal;
    }

    // Imprime todos los productos disponibles actualmente en el HashMap
    public void mostrarCatalogo() {
        System.out.println("=== CATALOGO DE CAFE PEDIDO ===");
        if (catalogo.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }
        for (Producto prod : catalogo.values()) {
            System.out.println(prod.ficha());
        }
    }

    // Imprime las categorías únicas guardadas en el HashSet
    public void mostrarCategorias() {
        System.out.println("=== CATEGORIAS UNICAS ===");
        for (String cat : categoriasUnicas) {
            System.out.println("- " + cat);
        }
    }

    // Imprime el historial de pedidos guardados en el ArrayList y el total acumulado
    public void mostrarHistorial() {
        System.out.println("=== HISTORIAL DE PEDIDOS ===");
        if (historialPedidos.isEmpty()) {
            System.out.println("Aún no hay pedidos registrados.");
        } else {
            for (int i = 0; i < historialPedidos.size(); i++) {
                System.out.println((i + 1) + ". " + historialPedidos.get(i));
            }
        }
        System.out.println("Total general de ventas: $" + totalVentas);
    }

    // Devuelve cuántos pedidos se han guardado en el ArrayList
    public int totalPedidosRegistrados() {
        return historialPedidos.size();
    }
}