// Archivo: src/com/jardinsecreto/vista/ProveedorView.java
package com.jardinsecreto.vista;

import com.jardinsecreto.modelo.Proveedor;
import java.util.List;
import java.util.Scanner;

public class ProveedorView {
    private Scanner scanner = new Scanner(System.in);

    public int mostrarMenu() {
        System.out.println("\n--- Mantenimiento de Proveedores ---");
        System.out.println("1. Agregar Proveedor");
        System.out.println("2. Listar Proveedores");
        System.out.println("3. Actualizar Proveedor");
        System.out.println("4. Eliminar Proveedor");
        System.out.println("5. Volver al Menú Principal");
        System.out.print("Seleccione una opción: ");
        int opcion = scanner.nextInt();
        scanner.nextLine(); // Limpiar el buffer del scanner
        return opcion;
    }

    public Proveedor obtenerDatosProveedor() {
        Proveedor p = new Proveedor();
        System.out.print("Ingrese nombre de la empresa: ");
        p.setNombreEmpresa(scanner.nextLine());
        System.out.print("Ingrese nombre del contacto: ");
        p.setContacto(scanner.nextLine());
        System.out.print("Ingrese teléfono: ");
        p.setTelefono(scanner.nextLine());
        return p;
    }

    public int obtenerIdProveedor() {
        System.out.print("Ingrese el ID del proveedor: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer
        return id;
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarProveedores(List<Proveedor> proveedores) {
        if (proveedores.isEmpty()) {
            mostrarMensaje("No hay proveedores registrados.");
        } else {
            System.out.println("\n--- Lista de Proveedores ---");
            for (Proveedor p : proveedores) {
                System.out.println(p);
            }
        }
    }
}