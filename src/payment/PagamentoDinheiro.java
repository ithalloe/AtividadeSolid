package payment;

public class PagamentoDinheiro implements FormaPagamento {

    private final double valorEntregue;

    public PagamentoDinheiro(double valorEntregue) {
        this.valorEntregue = valorEntregue;
    }

    @Override
    public void processarPagamento(double valor) {
        double troco = valorEntregue - valor;
        if (troco < 0) {
            System.out.printf("[Pagamento] Dinheiro insuficiente. Faltam R$ %.2f.%n", Math.abs(troco));
        } else {
            System.out.printf("[Pagamento] Dinheiro | Valor: R$ %.2f | Troco: R$ %.2f.%n", valor, troco);
        }
    }
}
