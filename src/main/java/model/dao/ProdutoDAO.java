
package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.Produto;

public class ProdutoDAO {

    // CADASTRAR
    public void create(Produto pr) {

        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String sql = "INSERT INTO Produto "
                    + "(descricaoProd, nomeProd, precoProd, quantidadeProd, valorTotal) "
                    + "VALUES (?, ?, ?, ?, ?)";

            stmt = con.prepareStatement(sql);

            stmt.setString(1, pr.getDescricaoProd());
            stmt.setString(2, pr.getNomeProd());
            stmt.setDouble(3, pr.getPrecoProd());
            stmt.setInt(4, pr.getQuantidadeProd());
            stmt.setDouble(5, pr.getValorTotal());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Produto cadastrado com sucesso!");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao cadastrar: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    // LISTAR TODOS
    public ArrayList<Produto> read() {

        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        ArrayList<Produto> lista = new ArrayList<>();

        try {
            String sql = "SELECT * FROM Produto";

            stmt = con.prepareStatement(sql);
            rs = stmt.executeQuery();

            while (rs.next()) {

                Produto pr = new Produto();

                pr.setIdProduto(rs.getInt("idProduto"));
                pr.setNomeProd(rs.getString("nomeProd"));
                pr.setDescricaoProd(rs.getString("descricaoProd"));
                pr.setPrecoProd(rs.getDouble("precoProd"));
                pr.setQuantidadeProd(rs.getInt("quantidadeProd"));
                pr.setValorTotal(rs.getDouble("valorTotal"));

                lista.add(pr);
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao consultar produtos: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return lista;
    }

    // BUSCAR POR ID
    public Produto read(int id) {

        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            String sql = "SELECT * FROM Produto WHERE idProduto = ?";

            stmt = con.prepareStatement(sql);
            stmt.setInt(1, id);

            rs = stmt.executeQuery();

            if (rs.next()) {

                Produto pr = new Produto();

                pr.setIdProduto(rs.getInt("idProduto"));
                pr.setNomeProd(rs.getString("nomeProd"));
                pr.setDescricaoProd(rs.getString("descricaoProd"));
                pr.setPrecoProd(rs.getDouble("precoProd"));
                pr.setQuantidadeProd(rs.getInt("quantidadeProd"));
                pr.setValorTotal(rs.getDouble("valorTotal"));

                return pr;
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao consultar produto: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return null;
    }

    // ATUALIZAR
    
// ATUALIZAR
    public void update(Produto pr) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        try {
            String sql = "UPDATE Produto SET "
                    + "descricaoProd = ?, "
                    + "nomeProd = ?, "
                    + "precoProd = ?, "
                    + "quantidadeProd = ?, "
                    + "valorTotal = ? "
                    + "WHERE idProduto = ?";

            stmt = con.prepareStatement(sql);
            stmt.setString(1, pr.getDescricaoProd());
            stmt.setString(2, pr.getNomeProd());
            stmt.setDouble(3, pr.getPrecoProd());
            stmt.setInt(4, pr.getQuantidadeProd());
            stmt.setDouble(5, pr.getValorTotal());
            stmt.setInt(6, pr.getIdProduto());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Produto atualizado com sucesso!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao atualizar produto: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    // EXCLUIR
    public void destroy(Produto pr) {

        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String sql = "DELETE FROM Produto WHERE idProduto = ?";

            stmt = con.prepareStatement(sql);
            stmt.setInt(1, pr.getIdProduto());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Produto excluído com sucesso!");

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao excluir produto: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
