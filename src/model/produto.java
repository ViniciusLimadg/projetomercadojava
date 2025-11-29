package model;

public class produto {
    protected int id;
    protected String nome;
    protected double preco;
    protected int estoque;

    public produto(int id, String nome, double preco, int estoque) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    public double calcularDesconto() {
        return preco;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public int getEstoque() { return estoque; }

    public void diminuirEstoque(int quantidade) {
        this.estoque -= quantidade;
    }

}
