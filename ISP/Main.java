package ISP;

public class Main {
    public static void main(String[] args) {
        Atendente atendente = new Atendente();
        Gerente gerente = new Gerente();
        Entregador entregador = new Entregador();

        atendente.criarPedido();
        atendente.enviarNotificacao("Seu pedido foi criado com sucesso!");
        gerente.gerarRelatorio();
        entregador.iniciarEntrega();
        entregador.finalizarEntrega();
    }
}
