import model.cliente;

import service.caixaService;
import service.filaClientes;
import service.historicoService;
import exception.estoque;

public class Main {

    public static void main(String[] args) {

        filaClientes fila = new filaClientes();
        historicoService historico = new historicoService();
        caixaService caixa = new caixaService(historico);

        fila.entrarNaFila(new cliente("João"));
        fila.entrarNaFila(new cliente("Maria"));

        while (!fila.filaVazia()) {

            cliente atual = fila.chamarProCaixa();
            System.out.println("\nAtendendo " + atual.getNome());

            try {
                caixa.venderProduto(4, 3);
            } catch (estoque e) {
                System.out.println(e.getMessage());
            }
        }

        historico.desfazerUltima();
    }
}