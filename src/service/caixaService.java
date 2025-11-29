package service;

import database.conexaoMysql;
import exception.estoque;
import model.produto;
import model.produtoPerecivel;

import java.sql.*;
import java.time.LocalDate;

public class caixaService {
    private historicoService historico;

    public caixaService(historicoService h) {
        this.historico = h;
    }

    public produto buscarProduto(int id) {
        try (Connection conn = conexaoMysql.conectar()) {

            String sql = "SELECT * FROM produtos WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (!rs.next()) return null;

            boolean perecivel = rs.getBoolean("perecivel");

            if (perecivel) {
                return new produtoPerecivel(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getDouble("preco"),
                        rs.getInt("estoque"),
                        rs.getDate("validade").toLocalDate()
                );
            }

            return new produto(
                    rs.getInt("id"),
                    rs.getString("nome"),
                    rs.getDouble("preco"),
                    rs.getInt("estoque")
            );

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void venderProduto(int id, int quantidade) throws estoque {

        produto p = buscarProduto(id);

        if (p == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        if (p.getEstoque() < quantidade) {
            throw new estoque("Estoque insuficiente!");
        }

        double valorFinal = p.calcularDesconto() * quantidade;

        atualizarEstoque(id, p.getEstoque() - quantidade);

        historico.registrar("Venda de " + quantidade + "x " + p.getNome());

        System.out.println("Venda concluída! Total: R$" + valorFinal);
    }

    private void atualizarEstoque(int id, int novoEstoque) {
        try (Connection conn = conexaoMysql.conectar()) {

            String sql = "UPDATE produtos SET estoque = ? WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, novoEstoque);
            ps.setInt(2, id);
            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
