package service;

import interfaces.GerenciadorPedidos;
import interfaces.Relatoravel;
import model.Pedido;
import repository.PedidoRepository;

import java.util.Optional;

public class CentralPedidos implements GerenciadorPedidos, Relatoravel {

    private final PedidoRepository repository;

    public CentralPedidos(PedidoRepository repository) {
        this.repository = repository;
    }

    @Override
    public void registrarPedido(Pedido pedido) {
        repository.salvar(pedido);
    }

    @Override
    public Pedido consultarPedido(int id) {
        Optional<Pedido> pedido = repository.buscarPorId(id);
        return pedido.orElseThrow(() ->
                new IllegalArgumentException("Pedido #" + id + " não encontrado."));
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("========================================");
        System.out.println("         RELATÓRIO DE PEDIDOS           ");
        System.out.println("========================================");
        var pedidos = repository.listarTodos();
        if (pedidos.isEmpty()) {
            System.out.println("Nenhum pedido registrado.");
        } else {
            pedidos.forEach(p -> System.out.printf(
                    "Pedido #%d | Cliente: %-15s | Total: R$ %.2f%n",
                    p.getId(), p.getNomeCliente(), p.calcularTotal()));
        }
        System.out.println("========================================");
    }
}
