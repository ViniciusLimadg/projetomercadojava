package model;

public  abstract class pessoa {
    protected String nome;

    public pessoa(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}
