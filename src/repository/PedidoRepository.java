package repository;

import model.Pedido;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class PedidoRepository {

    private final List<Pedido> pedidos = new ArrayList<>();

    public void salvar(Pedido pedido) {
        if (pedido == null) {
            throw new IllegalArgumentException("Pedido não pode ser nulo.");
        }
        pedidos.add(pedido);
        System.out.println("[Repositório] Pedido #" + pedido.getId() + " salvo com sucesso.");
    }

    public Optional<Pedido> buscarPorId(int id) {
        return pedidos.stream()
                .filter(p -> p.getId() == id)
                .findFirst();
    }

    public List<Pedido> listarTodos() {
        return Collections.unmodifiableList(pedidos);
    }
}
