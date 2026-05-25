package model;

public class Bebida extends Produto {

    private int volumeMl;

    public Bebida(String nome, int volumeMl, double preco) {
        super(nome, preco);
        this.volumeMl = volumeMl;
    }

    public int getVolumeMl() {
        return volumeMl;
    }

    @Override
    public String getDescricao() {
        return String.format("Bebida: %s | %dml | R$ %.2f", nome, volumeMl, preco);
    }
}
