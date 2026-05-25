package model;

public class Pizza extends Produto {

    private String sabor;

    public Pizza(String nome, String sabor, double preco) {
        super(nome, preco);
        this.sabor = sabor;
    }

    public String getSabor() {
        return sabor;
    }

    @Override
    public String getDescricao() {
        return String.format("Pizza: %s | Sabor: %s | R$ %.2f", nome, sabor, preco);
    }
}
