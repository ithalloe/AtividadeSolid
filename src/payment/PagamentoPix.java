package payment;

public class PagamentoPix implements FormaPagamento {

    private final String chavePix;

    public PagamentoPix(String chavePix) {
        this.chavePix = chavePix;
    }

    @Override
    public void processarPagamento(double valor) {
        System.out.printf("[Pagamento] PIX para chave: %s | Valor: R$ %.2f | Confirmado.%n",
                chavePix, valor);
    }
}
