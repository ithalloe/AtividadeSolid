package notification;

public class NotificacaoEmail implements ServicoNotificacao {

    @Override
    public void enviar(String destinatario, String mensagem) {
        System.out.printf("[Email] Para: %s | Mensagem: %s%n", destinatario, mensagem);
    }
}
