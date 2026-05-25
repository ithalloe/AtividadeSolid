package interfaces;

import model.Pedido;

public interface GerenciadorEntregas {

    void despacharEntrega(Pedido pedido);

    String consultarStatusEntrega(int pedidoId);
}
