// Archivo: src/com/jardinsecreto/vista/ProductoView.java
package com.jardinsecreto.vista;

import com.jardinsecreto.modelo.Producto;
import java.util.List;
import java.util.Scanner;

public class ProductoView {
    private Scanner scanner = new Scanner(System.in);

    public int mostrarMenu() {
        System.out.println("\n--- Mantenimiento de Productos ---");
        System.out.println("1. Agregar Producto");
        System.out.println("2. Listar Productos");
        System.out.println("3. Actualizar Producto");
        System.out.println("4. Eliminar Producto");
        System.out.println("5. Volver al Menú Principal");
        System.out.print("Seleccione una opción: ");
        int opcion = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer
        return opcion;
    }

    public Producto obtenerDatosProducto() {
        Producto p = new Producto();
        System.out.print("Ingrese nombre del producto: ");
        p.setNombre(scanner.nextLine());
        System.out.print("Ingrese descripción: ");
        p.setDescripcion(scanner.nextLine());
        System.out.print("Ingrese precio de costo (ej: 15.50): ");
        p.setPrecioCosto(scanner.nextDouble());
        System.out.print("Ingrese stock inicial: ");
        p.setStock(scanner.nextInt());
        scanner.nextLine(); // Limpiar buffer
        return p;
    }

    public int obtenerIdProducto() {
        System.out.print("Ingrese el ID del producto: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer
        return id;
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarProductos(List<Producto> productos) {
        if (productos.isEmpty()) {
            mostrarMensaje("No hay productos en el inventario.");
        } else {
            System.out.println("\n--- Inventario de Productos ---");
            for (Producto p : productos) {
                System.out.println(p);
            }
        }
    }
}