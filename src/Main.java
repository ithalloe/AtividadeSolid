import display.PedidoDisplay;
import model.Bebida;
import model.Hamburguer;
import model.Pizza;
import model.Produto;
import notification.CentralNotificacoes;
import notification.NotificacaoEmail;
import notification.NotificacaoSMS;
import notification.NotificacaoWhatsApp;
import payment.PagamentoCartao;
import payment.PagamentoDinheiro;
import payment.PagamentoPix;
import payment.ProcessadorPagamento;
import repository.PedidoRepository;
import service.CentralPedidos;
import service.PedidoService;
import service.ServicoEntregas;
import model.Pedido;

public class Main {

    public static void main(String[] args) {

        PedidoService pedidoService = new PedidoService();
        PedidoRepository repository = new PedidoRepository();
        PedidoDisplay display = new PedidoDisplay();

        Pedido pedido1 = pedidoService.criarPedido("Ana Silva");

        Produto pizza = new Pizza("Margherita", "Tomate e Mussarela", 45.00);
        Produto hamburguer = new Hamburguer("Smash Burger", true, 32.00);
        Produto bebida = new Bebida("Coca-Cola", 350, 8.00);

        pedidoService.adicionarItem(pedido1, pizza);
        pedidoService.adicionarItem(pedido1, hamburguer);
        pedidoService.adicionarItem(pedido1, bebida);

        repository.salvar(pedido1);
        display.exibir(pedido1);

        System.out.println("\n--- Formas de Pagamento ---");

        ProcessadorPagamento pagCartao = new ProcessadorPagamento(new PagamentoCartao("1234567890123456"));
        pagCartao.pagar(pedido1);

        ProcessadorPagamento pagPix = new ProcessadorPagamento(new PagamentoPix("ana@email.com"));
        pagPix.pagar(pedido1);

        ProcessadorPagamento pagDinheiro = new ProcessadorPagamento(new PagamentoDinheiro(100.00));
        pagDinheiro.pagar(pedido1);

        System.out.println("\n--- Descrições dos Produtos (LSP) ---");
        Produto[] produtos = { pizza, hamburguer, bebida };
        for (Produto p : produtos) {
            System.out.println(p.getDescricao());
        }

        System.out.println("\n--- Central de Pedidos (ISP) ---");
        CentralPedidos central = new CentralPedidos(repository);

        Pedido pedido2 = pedidoService.criarPedido("Carlos Souza");
        pedidoService.adicionarItem(pedido2, new Pizza("Calabresa", "Calabresa e Cebola", 42.00));
        central.registrarPedido(pedido2);
        central.gerarRelatorio();

        ServicoEntregas entregas = new ServicoEntregas();
        entregas.despacharEntrega(pedido1);
        entregas.despacharEntrega(pedido2);
        System.out.println("Status pedido #1: " + entregas.consultarStatusEntrega(1));

        System.out.println("\n--- Notificações (DIP) ---");

        CentralNotificacoes notifEmail = new CentralNotificacoes(new NotificacaoEmail());
        notifEmail.enviarNotificacao("ana@email.com", "Seu pedido #1 foi confirmado!");

        CentralNotificacoes notifSMS = new CentralNotificacoes(new NotificacaoSMS());
        notifSMS.enviarNotificacao("+5511999990000", "Pedido #1 saiu para entrega.");

        CentralNotificacoes notifWhats = new CentralNotificacoes(new NotificacaoWhatsApp());
        notifWhats.enviarNotificacao("+5511999990000", "Pedido #2 confirmado! Obrigado.");
    }
}
