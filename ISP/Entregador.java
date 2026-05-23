package ISP;

public class Entregador implements EntregaService {
    public void iniciarEntrega() {
        System.out.println("Entrega iniciada pelo entregador.");
    }

    public void finalizarEntrega() {
        System.out.println("Entrega finalizada pelo entregador.");
    }
}
