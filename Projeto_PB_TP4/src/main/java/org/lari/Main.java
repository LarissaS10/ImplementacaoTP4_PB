package org.lari;

public class Main {
    public static void main(String[] args) {
        //Criando cliente
        Cliente cliente = new Cliente("Larissa", "larissa@email.com", "1234");
        System.out.println("Dados do Cliente: " + cliente.toString());

        //Endereço de entrega
        Endereco endereco = new Endereco("Rua Jesus", "Cidade Socorro", "Estado Por Favor", "12345-678");
        System.out.println("\nEndereço cadastrado: " + endereco.toString());

        //Cria o pedido
        Pedido pedido = cliente.realizarPedido(endereco);

        //Adiciona produtos
        pedido.adicionarProduto(new Produto("Notebook", 3500.0, 1));
        pedido.adicionarProduto(new Produto("Mouse", 150.0, 1));
        System.out.println("\nResumo do Pedido: ");
        pedido.getProdutos().forEach(produto -> {
            System.out.println(produto.toString());
        });

        //Confirma pedido
        pedido.confirmarPedido();

        //Pagamento
        Pagamento pagamento = new Pagamento("Cartão de Crédito");
        SistemaPagamento sistemaPagamento = new SistemaPagamento();
        System.out.println("Forma de Pagamento: " + pagamento.getTipo());

        if (sistemaPagamento.autenticarTransacao(pagamento)) {
            if (sistemaPagamento.validarTransacao(pagamento)) {
                System.out.println("\nPagamento Aprovado!");
            }
        }

        //Envia notificação
        Notificacao notificacao = new Notificacao("Seu pedido foi confirmado!", pedido);
        System.out.println(notificacao.toString());

        HistoricoPedido historico = new HistoricoPedido(cliente);
        historico.adicionarPedido(pedido);
        System.out.println("\nHistórico do Cliente " + historico.getCliente().getNome());
        historico.getPedidos().forEach(pedidoHistorico -> {
            pedidoHistorico.getProdutos().forEach(produtoHistorico -> {
                System.out.println(produtoHistorico.toString());
            });
        });
    }
}




