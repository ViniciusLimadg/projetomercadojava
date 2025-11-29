package model;
import java.time.LocalDate;

public class produtoPerecivel  extends produto{private LocalDate validade;

    public produtoPerecivel(int id, String nome, double preco, int estoque, LocalDate validade) {
        super(id, nome, preco, estoque);
        this.validade = validade;
    }

    @Override
    public double calcularDesconto() {
        return preco * 0.90;
    }

    public LocalDate getValidade() {
        return validade;
    }

}
