package cafepedido;


import java.util.Scanner;

// Clase main con el menú para probar el sistema de cafetería
public class Menu {
    public static void main(String[] args) {
        // Crea el gestor que guarda el catálogo, el historial y las categorías únicas
        GestorCafe gestor = new GestorCafe();

        // Carga productos iniciales en el catálogo para poder probar rápido
        cargarMenuInicial(gestor);

        // Scanner 
        Scanner scanner = new Scanner(System.in);
        int opcion = -1;

        // Repite el menú hasta que el usuario elija 0 
        while (opcion != 0) {
            mostrarMenu();
            System.out.print("Elige una opcion: ");

            String entradaMenu = scanner.nextLine().trim();
            try {
                // Convierte el texto escrito a número entero
                opcion = Integer.parseInt(entradaMenu);
            } catch (NumberFormatException e) {
                // Si escribió letras o algo que no es número, avisa y vuelve a mostrar el menú
                System.out.println("Error: escribe un numero valido del menu.");
                opcion = -1;
                continue;
            }

            // Evalúa la opción elegida por el usuario
            if (opcion == 1) {
                gestor.mostrarCatalogo();
            } else if (opcion == 2) {
                registrarNuevoPedido(gestor, scanner);
            } else if (opcion == 3) {
                gestor.mostrarHistorial();
            } else if (opcion == 4) {
                gestor.mostrarCategorias();
            } else if (opcion == 5) {
                probarExcepciones(gestor);
            } else if (opcion == 0) {
                System.out.println("Saliendo del sistema CafePedido...");
            } else {
                System.out.println("Opcion no valida, intenta de nuevo.");
            }
        }

        // Cierra el Scanner al terminar el programa
        scanner.close();
    }

    // Imprime las opciones disponibles 
    private static void mostrarMenu() {
        System.out.println("\n================ CAFE PEDIDO ================");
        System.out.println("1. Ver catalogo de productos");
        System.out.println("2. Registrar un pedido");
        System.out.println("3. Ver historial de pedidos y ventas");
        System.out.println("4. Ver categorias unicas ");
        System.out.println("5. Probar errores personalizados ");
        System.out.println("0. Salir");
    }

    // Registra algunas bebidas y alimentos de ejemplo
    private static void cargarMenuInicial(GestorCafe gestor) {
        gestor.agregarProducto(new Bebida("B01", "Cafe Americano", 38.0, "Mediano", 10.0));
        gestor.agregarProducto(new Bebida("B02", "Capuccino", 48.0, "Grande", 12.0));
        gestor.agregarProducto(new Bebida("B03", "Matcha Latte", 55.0, "Mediano", 15.0));
        gestor.agregarProducto(new Alimento("A01", "Croissant", 42.0, true, 8.0));
        gestor.agregarProducto(new Alimento("A02", "Sandwich de Pavo", 65.0, false, 12.0));
    }

    // Pide datos de un pedido y atrapa excepciones si hay error
    private static void registrarNuevoPedido(GestorCafe gestor, Scanner scanner) {
        try {
            System.out.print("Ingresa el ID del producto (ej. B01 o A01): ");
            String id = scanner.nextLine();

            System.out.print("Ingresa la cantidad: ");
            int cantidad = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Lleva extra? (s/n): ");
            String respExtra = scanner.nextLine().trim().toLowerCase();
            boolean llevaExtra = respExtra.equals("s") || respExtra.equals("si");

            // Puede lanzar ProductoNoExisteEx o CantidadInvalidaEx
            double total = gestor.registrarPedido(id, cantidad, llevaExtra);
            System.out.println("Pedido registrado con exito. Total a cobrar: $" + total);
        } catch (ProductoNoExisteEx e) {
            // Se ejecuta si el ID no existe 
            System.out.println("Aviso de catalogo: " + e.getMessage());
        } catch (CantidadInvalidaEx e) {
            // Se ejecuta si la cantidad está fuera del rango permitido
            System.out.println("Aviso de cantidad: " + e.getMessage());
        } catch (NumberFormatException e) {
            // Se ejecuta si la cantidad no se pudo convertir a entero
            System.out.println("Error: la cantidad debe ser un numero entero.");
        }
    }

    // Ejecuta pruebas automáticas de las excepciones para demostrar su funcionamiento
    private static void probarExcepciones(GestorCafe gestor) {
        System.out.println("\n--- Prueba 1: ID inexistente  ---");
        try {
            gestor.registrarPedido("X99", 1, false);
        } catch (ProductoNoExisteEx | CantidadInvalidaEx e) {
            System.out.println("Capturada correctamente: " + e.getMessage());
        }

        System.out.println("\n--- Prueba 2: Cantidad fuera de rango  ---");
        try {
            gestor.registrarPedido("B01", 99, true);
        } catch (ProductoNoExisteEx | CantidadInvalidaEx e) {
            System.out.println("Capturada correctamente: " + e.getMessage());
        }
    }
}