package DIP;

public class SistemaNotificacao {
    private CanalNotificacao canalNotificacao;

    public SistemaNotificacao(CanalNotificacao canalNotificacao) {
        this.canalNotificacao = canalNotificacao;
    }

    public void notificarPedidoCriado() {
        canalNotificacao.enviar("Seu pedido foi criado e está sendo preparado.");
    }
}
