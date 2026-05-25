package interfaces;

import model.Pedido;

public interface GerenciadorPedidos {

    void registrarPedido(Pedido pedido);

    Pedido consultarPedido(int id);
}
