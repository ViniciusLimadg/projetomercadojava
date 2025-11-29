package service;
import java.util.Stack;

public class historicoService {
    private Stack<String> historico = new Stack<>();

    public void registrar(String operacao) {
        historico.push(operacao);
    }

    public void desfazerUltima() {
        if (!historico.isEmpty()) {
            System.out.println("Desfeito: " + historico.pop());
        } else {
            System.out.println("Nada para desfazer.");
        }
    }
}
