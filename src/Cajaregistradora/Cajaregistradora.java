package Cajaregistradora;

// Se agregaron las importaciones necesarias para evitar errores de compilación
import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

class Producto {
    String nombre;
    double precio;

    Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }
}

public class Cajaregistradora {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
    
        Map<Integer, Producto> catalogo = new HashMap<>();
        catalogo.put(101, new Producto("Pan", 0.50));
        catalogo.put(102, new Producto("Leche", 1.25));
        catalogo.put(103, new Producto("Huevos", 2.75));
        catalogo.put(104, new Producto("Queso", 3.40));
        catalogo.put(105, new Producto("Café", 2.10));
        catalogo.put(106, new Producto("Azúcar", 1.00));
        catalogo.put(107, new Producto("Arroz", 0.80));
        catalogo.put(108, new Producto("Frijoles", 1.50));
        catalogo.put(109, new Producto("Aceite", 4.00));
        catalogo.put(110, new Producto("Jabón", 0.90));
        catalogo.put(111, new Producto("Shampoo", 5.50));
        catalogo.put(112, new Producto("Pasta", 1.20));
        catalogo.put(113, new Producto("Salsa", 1.75));
        catalogo.put(114, new Producto("Galletas", 2.00));
        catalogo.put(115, new Producto("Refresco", 1.80));

        List<String> detalleCompra = new ArrayList<>();
        double subtotal = 0;
        boolean continuar = true;

        System.out.println("===== SIMULADOR DE PUNTO DE VENTA =====");

        while (continuar) {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Ver catálogo");
            System.out.println("2. Agregar producto");
            System.out.println("3. Finalizar compra");
            System.out.print("Seleccione una opción: ");
            
            int opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("\nCatálogo de productos:");
                    for (int codigo : catalogo.keySet()) {
                        Producto p = catalogo.get(codigo);
                        System.out.printf("%d - %s ($%.2f)%n", codigo, p.nombre, p.precio);
                    }
                    break;

                case 2:
                    System.out.print("\nIngrese el código del producto: ");
                    int codigo = entrada.nextInt();

                    if (catalogo.containsKey(codigo)) {
                        System.out.print("Cantidad: ");
                        int cantidad = entrada.nextInt();

                        Producto p = catalogo.get(codigo);
                        double totalProducto = p.precio * cantidad;
                        subtotal += totalProducto;

                        detalleCompra.add(p.nombre + " x" + cantidad + " = $" + String.format("%.2f", totalProducto));
                        System.out.println("Agregado: " + p.nombre + " x" + cantidad + " = $" + String.format("%.2f", totalProducto));
                    } else {
                        System.out.println("Código inválido. Producto no encontrado.");
                    }
                    break;

                case 3:
                    double iva = subtotal * 0.13;
                    double total = subtotal + iva;

                    System.out.println("\n===== FACTURA =====");
                    for (String linea : detalleCompra) {
                        System.out.println(linea);
                    }
                    System.out.println("Subtotal: $" + String.format("%.2f", subtotal));
                    System.out.println("IVA (13%): $" + String.format("%.2f", iva));
                    System.out.println("Total a pagar: $" + String.format("%.2f", total));

                    System.out.println("\nSeleccione método de pago:");
                    System.out.println("1. Efectivo");
                    System.out.println("2. Tarjeta");
                    System.out.println("3. Transferencia");
                    System.out.print("Opción: ");
                    int metodo = entrada.nextInt();

                    double pago = 0;
                    double cambio = 0;

                    switch (metodo) {
                        case 1: 
                            System.out.print("Ingrese el monto entregado: ");
                            pago = entrada.nextDouble();
                            cambio = pago - total;
                            if (cambio < 0) {
                                System.out.println("Monto insuficiente. Faltan $" + String.format("%.2f", Math.abs(cambio)));
                            } else {
                                System.out.println("Cambio a devolver: $" + String.format("%.2f", cambio));
                            }
                            break;

                        case 2: 
                            System.out.println("Pago con tarjeta procesado exitosamente.");
                            pago = total;
                            break;

                        case 3: 
                            System.out.println("Transferencia confirmada.");
                            pago = total;
                            break;

                        default:
                            System.out.println("Método inválido. Se asume pago exacto.");
                            pago = total;
                    }

                    System.out.println("\n===== TICKET =====");
                    for (String linea : detalleCompra) {
                        System.out.println(linea);
                    }
                    System.out.println("Subtotal: $" + String.format("%.2f", subtotal));
                    System.out.println("IVA: $" + String.format("%.2f", iva));
                    System.out.println("Total: $" + String.format("%.2f", total));
                    System.out.println("Pago: $" + String.format("%.2f", pago));
                    System.out.println("Cambio: $" + String.format("%.2f", cambio));
                    System.out.println("¡Gracias por su compra!");
                    
                    // Pregunta corregida para decidir si continuar con una nueva compra o salir
                    System.out.print("\n¿Desea realizar otra compra? (s/n): ");
                    String respuesta = entrada.next();
                    if (respuesta.equalsIgnoreCase("s")) {
                        detalleCompra.clear();
                        subtotal = 0;
                    } else {
                        System.out.println("Saliendo del sistema. ¡Hasta luego!");
                        continuar = false; 
                    }
                    break;

                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        }
        entrada.close();
    }
}