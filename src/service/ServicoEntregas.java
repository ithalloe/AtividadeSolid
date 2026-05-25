package service;

import interfaces.GerenciadorEntregas;
import model.Pedido;

import java.util.HashMap;
import java.util.Map;

public class ServicoEntregas implements GerenciadorEntregas {

    private final Map<Integer, String> statusEntregas = new HashMap<>();

    @Override
    public void despacharEntrega(Pedido pedido) {
        statusEntregas.put(pedido.getId(), "Em trânsito");
        System.out.println("[Entrega] Pedido #" + pedido.getId()
                + " despachado para " + pedido.getNomeCliente() + ".");
    }

    @Override
    public String consultarStatusEntrega(int pedidoId) {
        return statusEntregas.getOrDefault(pedidoId, "Não despachado");
    }
}
