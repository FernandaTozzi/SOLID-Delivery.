package OCP;

public class ProcessadorPagamento {
    public void processarPagamento(FormaPagamento formaPagamento, double valor) {
        formaPagamento.pagar(valor);
    }
}
