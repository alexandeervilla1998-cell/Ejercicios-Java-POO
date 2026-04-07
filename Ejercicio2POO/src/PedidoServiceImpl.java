public class PedidoServiceImpl implements PedidoService {

    @Override
    public void procesarPedido(Pedido pedido) {
        System.out.println("\n=== PROCESANDO PEDIDO ===");
        System.out.println("Procesando pedido para: " + pedido.getCliente().getNombre());
        // Llamar a mostrarPedido() para mostrar toda la información
        pedido.mostrarPedido();
        System.out.println("¡Pedido procesado con éxito!");
    }
}
