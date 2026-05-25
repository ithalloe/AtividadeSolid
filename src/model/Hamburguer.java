package model;

public class Hamburguer extends Produto {

    private boolean temBacon;

    public Hamburguer(String nome, boolean temBacon, double preco) {
        super(nome, preco);
        this.temBacon = temBacon;
    }

    public boolean isTemBacon() {
        return temBacon;
    }

    @Override
    public String getDescricao() {
        String bacon = temBacon ? "com bacon" : "sem bacon";
        return String.format("Hamburguer: %s | %s | R$ %.2f", nome, bacon, preco);
    }
}
