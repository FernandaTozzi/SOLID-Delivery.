package OCP;

public class Main {
    public static void main(String[] args) {
        ProcessadorPagamento processador = new ProcessadorPagamento();

        processador.processarPagamento(new PagamentoCartao(), 45.90);
        processador.processarPagamento(new PagamentoPix(), 32.50);
        processador.processarPagamento(new PagamentoDinheiro(), 28.00);
    }
}
