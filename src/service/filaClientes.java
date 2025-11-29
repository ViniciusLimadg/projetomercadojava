package service;

import model.cliente;
import java.util.LinkedList;
import java.util.Queue;

public class filaClientes {

    private Queue<cliente> fila = new LinkedList<>();

    public void entrarNaFila(cliente c) {
        fila.add(c);
        System.out.println(c.getNome() + " entrou na fila.");
    }

    public cliente chamarProCaixa() {
        return fila.poll(); // remove primeiro
    }

    public boolean filaVazia() {
        return fila.isEmpty();
    }

}
