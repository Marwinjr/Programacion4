// Archivo: src/com/jardinsecreto/controlador/ProductoController.java
package com.jardinsecreto.controlador;

import com.jardinsecreto.modelo.Producto;
import com.jardinsecreto.modelo.ProductoDAO;
import com.jardinsecreto.vista.ProductoView;
import java.util.List;

public class ProductoController {
    private ProductoDAO modelo;
    private ProductoView vista;

    public ProductoController(ProductoDAO modelo, ProductoView vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void iniciar() {
        while (true) {
            int opcion = vista.mostrarMenu();
            switch (opcion) {
                case 1: // Agregar
                    Producto pNuevo = vista.obtenerDatosProducto();
                    if (modelo.agregarProducto(pNuevo)) {
                        vista.mostrarMensaje("Producto agregado exitosamente.");
                    } else {
                        vista.mostrarMensaje("Error al agregar producto.");
                    }
                    break;
                case 2: // Listar
                    List<Producto> lista = modelo.obtenerTodos();
                    vista.mostrarProductos(lista);
                    break;
                case 3: // Actualizar
                    vista.mostrarProductos(modelo.obtenerTodos());
                    int idAct = vista.obtenerIdProducto();
                    Producto pAct = vista.obtenerDatosProducto();
                    pAct.setId(idAct);
                    if (modelo.actualizarProducto(pAct)) {
                        vista.mostrarMensaje("Producto actualizado.");
                    } else {
                        vista.mostrarMensaje("Error al actualizar.");
                    }
                    break;
                case 4: // Eliminar
                    vista.mostrarProductos(modelo.obtenerTodos());
                    int idDel = vista.obtenerIdProducto();
                    if (modelo.eliminarProducto(idDel)) {
                        vista.mostrarMensaje("Producto eliminado.");
                    } else {
                        vista.mostrarMensaje("Error al eliminar.");
                    }
                    break;
                case 5: // Salir
                    return; // Vuelve al menú principal
                default:
                    vista.mostrarMensaje("Opción no válida.");
            }
        }
    }
}