package SRP;

public class PedidoService {
    public Pedido criarPedido(int numero, String cliente, String item, double valor) {
        return new Pedido(numero, cliente, item, valor);
    }
}
