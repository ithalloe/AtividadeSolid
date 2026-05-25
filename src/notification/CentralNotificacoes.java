package notification;

import interfaces.Notificavel;

public class CentralNotificacoes implements Notificavel {

    private final ServicoNotificacao servico;

    public CentralNotificacoes(ServicoNotificacao servico) {
        this.servico = servico;
    }

    @Override
    public void enviarNotificacao(String destinatario, String mensagem) {
        servico.enviar(destinatario, mensagem);
    }
}
