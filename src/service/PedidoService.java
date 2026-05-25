package service;

import model.Pedido;
import model.Produto;

public class PedidoService {

    private int proximoId = 1;

    public Pedido criarPedido(String nomeCliente) {
        if (nomeCliente == null || nomeCliente.isBlank()) {
            throw new IllegalArgumentException("Nome do cliente não pode ser vazio.");
        }
        return new Pedido(proximoId++, nomeCliente);
    }

    public void adicionarItem(Pedido pedido, Produto produto) {
        if (pedido == null || produto == null) {
            throw new IllegalArgumentException("Pedido e produto não podem ser nulos.");
        }
        pedido.adicionarItem(produto);
    }
}
