package notification;

public class NotificacaoWhatsApp implements ServicoNotificacao {

    @Override
    public void enviar(String destinatario, String mensagem) {
        System.out.printf("[WhatsApp] Para: %s | Mensagem: %s%n", destinatario, mensagem);
    }
}
