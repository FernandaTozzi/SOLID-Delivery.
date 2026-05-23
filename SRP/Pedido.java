package SRP;

public class Pedido {
    private int numero;
    private String cliente;
    private String item;
    private double valor;

    public Pedido(int numero, String cliente, String item, double valor) {
        this.numero = numero;
        this.cliente = cliente;
        this.item = item;
        this.valor = valor;
    }

    public int getNumero() {
        return numero;
    }

    public String getCliente() {
        return cliente;
    }

    public String getItem() {
        return item;
    }

    public double getValor() {
        return valor;
    }
}
