// Archivo: src/com/jardinsecreto/controlador/ProveedorController.java
package com.jardinsecreto.controlador;

import com.jardinsecreto.modelo.Proveedor;
import com.jardinsecreto.modelo.ProveedorDAO;
import com.jardinsecreto.vista.ProveedorView;
import java.util.List;

public class ProveedorController {
    private ProveedorDAO modelo;
    private ProveedorView vista;

    public ProveedorController(ProveedorDAO modelo, ProveedorView vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void iniciar() {
        buclePrincipal: // Etiqueta para poder romper el bucle desde el switch
        while (true) {
            int opcion = vista.mostrarMenu();
            switch (opcion) {
                case 1: // Agregar
                    Proveedor pNuevo = vista.obtenerDatosProveedor();
                    if (modelo.agregarProveedor(pNuevo)) {
                        vista.mostrarMensaje("Proveedor agregado exitosamente.");
                    } else {
                        vista.mostrarMensaje("Error al agregar el proveedor.");
                    }
                    break;
                case 2: // Listar
                    List<Proveedor> lista = modelo.obtenerTodos();
                    vista.mostrarProveedores(lista);
                    break;
                case 3: // Actualizar
                    vista.mostrarProveedores(modelo.obtenerTodos()); // Muestra la lista para elegir ID
                    int idAct = vista.obtenerIdProveedor();
                    Proveedor pAct = vista.obtenerDatosProveedor();
                    pAct.setId(idAct); // Asigna el ID al objeto a actualizar
                    if (modelo.actualizarProveedor(pAct)) {
                        vista.mostrarMensaje("Proveedor actualizado correctamente.");
                    } else {
                        vista.mostrarMensaje("Error al actualizar el proveedor.");
                    }
                    break;
                case 4: // Eliminar
                    vista.mostrarProveedores(modelo.obtenerTodos());
                    int idDel = vista.obtenerIdProveedor();
                    if (modelo.eliminarProveedor(idDel)) {
                        vista.mostrarMensaje("Proveedor eliminado correctamente.");
                    } else {
                        vista.mostrarMensaje("Error al eliminar el proveedor.");
                    }
                    break;
                case 5: // Salir
                    break buclePrincipal; // Rompe el while y termina el método
                default:
                    vista.mostrarMensaje("Opción no válida. Intente de nuevo.");
            }
        }
    }
}