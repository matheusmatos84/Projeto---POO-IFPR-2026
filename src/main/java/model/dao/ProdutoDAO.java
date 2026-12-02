/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.bean.Pedido;
import java.sql.Timestamp;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.Cliente;
import model.bean.Produto;
import model.bean.Usuario;

/**
 *
 * @author Aluno
 */
public class ProdutoDAO {
    public void create(Produto pr) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        try{
            String query = "INSERT INTO Produto (descricaoProd, nomeProd, precoProd, quantidadeProd) VALUES(?, ?, ?, ?)";
            stmt = con.prepareStatement(query);
            stmt.setString(1, pr.getDescricaoProd());
            stmt.setString(2, pr.getNomeProd());
            stmt.setDouble(3, pr.getPrecoProd());
            stmt.setInt(4, pr.getQuantidadeProd());
           
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Produto Retirado com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao retirar Produto. ERRO: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public ArrayList<Produto> read(){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Produto> listaProdutos = new ArrayList();
        
        try {
            String query = "SELECT * FROM Produto";
            stmt = con.prepareStatement(query);
            
            rs = stmt.executeQuery();
            while(rs.next()){
                Produto pr = new Produto();
                pr.setIdProduto(rs.getInt("idProduto"));
                pr.setDescricaoProd(rs.getString("descricaoProd"));
                pr.setNomeProd(rs.getString("nomeProd"));
                pr.setPrecoProd(rs.getDouble("precoProd"));
                
                listaProdutos.add(pr);
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Produtos. ERRO: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        
        return listaProdutos;
    }
    
    public Produto read(int id){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            String query = "SELECT * FROM Produto";
            stmt = con.prepareStatement(query);
            
            rs = stmt.executeQuery();
            while(rs.next()){
                Produto pr = new Produto();
                pr.setIdProduto(rs.getInt("idProduto"));
                pr.setDescricaoProd(rs.getString("descricaoProd"));
                pr.setNomeProd(rs.getString("nomeProd"));
                pr.setPrecoProd(rs.getDouble("precoProd"));
                
                return pr;
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Produto. ERRO: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }
        
        return null;
    }
    
    public void update(Produto pr){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "UPDATE Produto SET descricaoProd = ?, nomeProd = ?, precoProd = ?, quantidadeProd = ? WHERE idProduto = ?";
            stmt = con.prepareStatement(query);
            stmt.setString(1, pr.getDescricaoProd());
            stmt.setString(2, pr.getNomeProd());
            stmt.setDouble(3, pr.getPrecoProd());
            stmt.setInt(4, pr.getQuantidadeProd());
            stmt.setInt(5, pr.getIdProduto());
           
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Produto Retirado com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao retirar Produto. ERRO: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
    
    public void destroy(Produto pr){
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        
        try{
            String query = "DELETE FROM Produto WHERE idProduto = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, pr.getIdProduto());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Produto destruido com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao destruir Produto. ERRO: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
