public class Main {
    public static void main(String[] args) {
        // 1. Crear un cliente
        System.out.println("=== CREANDO CLIENTE ===");
        Cliente cliente = new Cliente("María González", "555-1234", "Av. Principal 123");

        // 2. Crear un producto
        System.out.println("\n=== CREANDO PRODUCTO ===");
        Producto producto = new Producto("Laptop HP", 850.99);

        // 3. Crear un pedido
        System.out.println("\n=== CREANDO PEDIDO ===");
        Pedido pedido = new Pedido(cliente, producto, 2);

        // 4. Crear el servicio usando la interfaz (polimorfismo)
        PedidoService pedidoService = new PedidoServiceImpl();

        // 5. Llamar procesarPedido (aquí se muestra el pedido automáticamente)
        pedidoService.procesarPedido(pedido);

        // 6. Demostración adicional de métodos
        System.out.println("\n=== DEMOSTRACIÓN ADICIONAL ===");
        cliente.mostrarDatos();
        producto.mostrarProducto();

        // 7. Demostrar la sobrescritura real del método saludar
        System.out.println("\n=== DEMOSTRACIÓN DE SOBRESCRITURA ===");
        cliente.saludar(); // Versión sobrescrita de Cliente

        // 8. Polimorfismo: usando la interfaz
        System.out.println("\n=== OTRO PEDIDO CON POLIMORFISMO ===");
        Cliente cliente2 = new Cliente("Carlos López", "555-5678", "Calle Secundaria 456");
        Producto producto2 = new Producto("Mouse Inalámbrico", 25.50);
        Pedido pedido2 = new Pedido(cliente2, producto2, 3);

        // Mismo servicio, diferente pedido
        pedidoService.procesarPedido(pedido2);
    }
}