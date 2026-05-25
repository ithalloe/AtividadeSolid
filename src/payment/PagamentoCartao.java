package payment;

public class PagamentoCartao implements FormaPagamento {

    private final String numeroCartao;

    public PagamentoCartao(String numeroCartao) {
        this.numeroCartao = numeroCartao;
    }

    @Override
    public void processarPagamento(double valor) {
        System.out.printf("[Pagamento] Cartão **** %s | Valor: R$ %.2f | Aprovado.%n",
                numeroCartao.substring(numeroCartao.length() - 4), valor);
    }
}
