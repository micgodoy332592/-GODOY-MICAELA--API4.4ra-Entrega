import java.util.InputMismatchException;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductoDAO dao = new ProductoDAO();
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n=== SISTEMA DEL VIVERO ETERNA PRIMAVERA ===");
            System.out.println("1. Registrar Producto");
            System.out.println("2. Listar Productos");
            System.out.println("3. Registrar Venta");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = sc.nextInt();

                switch (opcion) {
                    case 1:
                        registrarProducto(sc, dao);
                        break;
                    case 2:
                        listarProductos(dao);
                        break;
                    case 3:
                        registrarVenta(sc, dao);
                        break;
                    case 0:
                        System.out.println("Saliendo...");
                        break;
                    default:
                        System.out.println("Opción inválida.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Ingrese solo números válidos.");
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
    }

    public static void registrarProducto(Scanner sc, ProductoDAO dao) throws Exception {
        sc.nextLine();
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Precio: ");
        double precio = sc.nextDouble();
        System.out.print("Stock Inicial: ");
        int stock = sc.nextInt();

        Producto p = new Producto(nombre, precio, stock);
        dao.guardar(p);
        System.out.println("Producto registrado.");
    }

    public static void listarProductos(ProductoDAO dao) throws Exception {
        System.out.println("\n=== Inventario ===");
        for (Producto p : dao.listarTodos()) {
            System.out.println(p);
        }
    }

    public static void registrarVenta(Scanner sc, ProductoDAO dao) throws Exception {
        System.out.print("Ingrese ID del producto: ");
        int id = sc.nextInt();
        System.out.print("Cantidad a vender: ");
        int cant = sc.nextInt();

        dao.descontarStock(id, cant);
        System.out.println("Venta registrada. Stock actualizado.");
    }
}
