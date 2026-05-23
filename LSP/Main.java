package LSP;

public class Main {
    public static void main(String[] args) {
        Cardapio cardapio = new Cardapio();

        Produto pizza = new Pizza("Pizza de Calabresa", 69.90);
        Produto hamburguer = new Hamburguer("Hambúrguer Artesanal", 45.50);
        Produto bebida = new Bebida("Suco Natural", 13.00);

        cardapio.exibirProduto(pizza);
        cardapio.exibirProduto(hamburguer);
        cardapio.exibirProduto(bebida);
    }
}
