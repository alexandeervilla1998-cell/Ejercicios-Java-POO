public class Pedido {
    // Atributos (composición)
    private Cliente cliente;
    private Producto producto;
    private int cantidad;

    // Constructor con parámetros (orden lógico: Cliente, Producto, cantidad)
    public Pedido(Cliente cliente, Producto producto, int cantidad) {
        this.cliente = cliente;
        this.producto = producto;
        this.cantidad = cantidad;
    }

    // Método calcularTotal (precio * cantidad)
    public double calcularTotal() {
        return producto.getPrecio() * cantidad;
    }

    // Método mostrarPedido
    public void mostrarPedido() {
        System.out.println("\n=== DETALLE DEL PEDIDO ===");
        System.out.println("Cliente: " + cliente.getNombre());
        System.out.println("Producto: " + producto.getNombre());
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Total: $" + calcularTotal());
    }

    // Getters
    public Cliente getCliente() {
        return cliente;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }
}