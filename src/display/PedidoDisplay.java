package display;

import model.Pedido;
import model.Produto;

public class PedidoDisplay {

    public void exibir(Pedido pedido) {
        System.out.println("========================================");
        System.out.println("           DETALHES DO PEDIDO           ");
        System.out.println("========================================");
        System.out.println("Pedido #:   " + pedido.getId());
        System.out.println("Cliente:    " + pedido.getNomeCliente());
        System.out.println("Data/Hora:  " + pedido.getDataCriacao());
        System.out.println("----------------------------------------");
        System.out.println("Itens:");
        for (Produto item : pedido.getItens()) {
            System.out.println("  - " + item.getDescricao());
        }
        System.out.println("----------------------------------------");
        System.out.printf("Total:      R$ %.2f%n", pedido.calcularTotal());
        System.out.println("========================================");
    }
}
