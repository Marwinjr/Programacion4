// ASEGÚRATE DE QUE ESTE NOMBRE COINCIDA CON TU PAQUETE EN NETBEANS
package inventariojardinsecreto;

// VERIFICA QUE ESTAS RUTAS Y NOMBRES DE CLASE SEAN CORRECTOS
import com.jardinsecreto.controlador.ProductoController;
import com.jardinsecreto.modelo.ProductoDAO;
import com.jardinsecreto.vista.ProductoView;
import com.jardinsecreto.controlador.ProveedorController;
import com.jardinsecreto.modelo.ProveedorDAO;
import com.jardinsecreto.vista.ProveedorView;
import java.util.Scanner; // Este error es muy raro, usualmente es por los otros problemas

public class InventarioJardinSecreto {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // --- MVC para Productos ---
        ProductoDAO productoDAO = new ProductoDAO();
        ProductoView productoView = new ProductoView();
        ProductoController productoController = new ProductoController(productoDAO, productoView);

        // --- MVC para Proveedores ---
        ProveedorDAO proveedorDAO = new ProveedorDAO();
        ProveedorView proveedorView = new ProveedorView();
        ProveedorController proveedorController = new ProveedorController(proveedorDAO, proveedorView);

        // Bucle del menú principal
        while (true) {
            System.out.println("\n★★★★ SISTEMA DE INVENTARIO - JARDÍN SECRETO ★★★★");
            System.out.println("==============================================");
            System.out.println("1. Gestionar Productos");
            System.out.println("2. Gestionar Proveedores");
            System.out.println("3. Salir del Sistema");
            System.out.print("Elija una opción: ");
            
            int opcion = 0;
            try {
                opcion = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("Error: Por favor, ingrese solo números.");
                scanner.nextLine(); 
                continue; 
            }
            
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("\n-> Entrando al módulo de Productos...");
                    productoController.iniciar();
                    break;
                case 2:
                    System.out.println("\n-> Entrando al módulo de Proveedores...");
                    proveedorController.iniciar();
                    break;
                case 3:
                    System.out.println("\n¡Gracias por usar el sistema! ¡Hasta luego! 👋");
                    return;
                default:
                    System.out.println("Opción inválida. Por favor, elija 1, 2 o 3.");
            }
        }
    }
}