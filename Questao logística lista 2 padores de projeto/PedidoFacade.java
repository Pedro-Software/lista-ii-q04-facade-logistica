public class PedidoFacade {

    public boolean realizarPedido(Produto produto) {
        System.out.println("Iniciando pedido do produto: " + produto.name);

        if (!ServicoEstoque.isAvailable(produto)) {
            System.out.println("Estoque: produto indisponível. Pedido cancelado.");
            return false;
        }
        System.out.println("Estoque: produto disponível.");

        if (!ServicoPagamento.makePayment()) {
            System.out.println("Pagamento: recusado. Pedido cancelado.");
            return false;
        }
        System.out.println("Pagamento: aprovado.");

        ServicoRemessa.shipProduct(produto);
        System.out.println("Remessa: produto enviado ao cliente.");

        return true;
    }
}