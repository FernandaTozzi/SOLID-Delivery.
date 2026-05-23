package SRP;

public class Main {
    public static void main(String[] args) {
        PedidoService service = new PedidoService();
        PedidoRepository repository = new PedidoRepository();
        PedidoRelatorio relatorio = new PedidoRelatorio();

        Pedido pedido = service.criarPedido(1, "Fernanda", "Pizza de Calabresa", 45.90);

        repository.salvar(pedido);
        relatorio.exibir(pedido);
    }
}
