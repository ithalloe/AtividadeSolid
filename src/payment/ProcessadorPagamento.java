package payment;

import model.Pedido;

public class ProcessadorPagamento {

    private final FormaPagamento formaPagamento;

    public ProcessadorPagamento(FormaPagamento formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public void pagar(Pedido pedido) {
        formaPagamento.processarPagamento(pedido.calcularTotal());
    }
}
