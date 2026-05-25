package model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pedido {

    private final int id;
    private final String nomeCliente;
    private final List<Produto> itens;
    private final LocalDateTime dataCriacao;

    public Pedido(int id, String nomeCliente) {
        this.id = id;
        this.nomeCliente = nomeCliente;
        this.itens = new ArrayList<>();
        this.dataCriacao = LocalDateTime.now();
    }

    public void adicionarItem(Produto produto) {
        itens.add(produto);
    }

    public int getId() {
        return id;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public List<Produto> getItens() {
        return Collections.unmodifiableList(itens);
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public double calcularTotal() {
        return itens.stream()
                .mapToDouble(Produto::getPreco)
                .sum();
    }
}
