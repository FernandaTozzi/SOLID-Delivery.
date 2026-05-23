package ISP;

public class Atendente implements PedidoService, NotificacaoService {
    public void criarPedido() {
        System.out.println("Pedido criado pelo atendente.");
    }

    public void cancelarPedido() {
        System.out.println("Pedido cancelado pelo atendente.");
    }

    public void enviarNotificacao(String mensagem) {
        System.out.println("Notificação ao cliente: " + mensagem);
    }
}
