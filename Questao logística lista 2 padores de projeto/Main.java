public class Main {
    public static void main(String[] args) {
        Produto produto = new Produto(1, "Notebook");

        PedidoFacade pedido = new PedidoFacade();
        boolean sucesso = pedido.realizarPedido(produto);

        if (sucesso) {
            System.out.println("Pedido concluído com sucesso!");
        } else {
            System.out.println("Não foi possível concluir o pedido.");
        }
    }
}