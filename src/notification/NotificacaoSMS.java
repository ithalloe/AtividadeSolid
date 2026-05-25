package notification;

public class NotificacaoSMS implements ServicoNotificacao {

    @Override
    public void enviar(String destinatario, String mensagem) {
        System.out.printf("[SMS] Para: %s | Mensagem: %s%n", destinatario, mensagem);
    }
}
