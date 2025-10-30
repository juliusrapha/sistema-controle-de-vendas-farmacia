
package dao;

import conexoes.Conexao;
import interfaces.InterfaceVendasDAO;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import model.ModeloVenda;
/**
 * @author Julius Raphael
 */
public class VendaDao implements InterfaceVendasDAO {

    private Connection conn = null;
    private PreparedStatement stmt = null;
    private String sql = "";
    
    
    // METDOS PARA SALVAR AS VENDAS 
    @Override
    public void salvarVenda(ModeloVenda vn) {
        
        sql = "INSERT INTO vendas (medicamento,quantidade,valor,data,usuario,cliente,situacao) VALUES (?,?,?,?,?,?,?)";
        
        try {
            conn = Conexao.criarConexao();
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, vn.getProduto());
            stmt.setInt(2, vn.getQuantidade());
            stmt.setDouble(3, vn.getValor());
            stmt.setString(4, vn.getData());
            stmt.setString(5, vn.getUsuario());
            stmt.setString(6, vn.getCliente());
            stmt.setString(7, vn.getSituacao());
            
            stmt.execute();
            JOptionPane.showMessageDialog(null, "Venda Cadastrada com sucesso");
        } catch (SQLException err) {
            JOptionPane.showMessageDialog(null, "[ERROR]: "+ err);
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, "[ERROR]: "+ er);
            }
        }
    }

    
    // METODO PARA EXCLUIR AS VENDAS
    @Override
    public void excluirVenda(int id) {
        sql = "DELETE FROM vendas WHERE id=?";
        
        try {
            conn = Conexao.criarConexao();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.execute();
            
            JOptionPane.showMessageDialog(null, "Venda Excluido");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Venda \n" + e);
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, "[ERROR]: " + er);
            }
        }
    }

    
    // METODO PARA BUSCAR AS VENDAS
    @Override
    public List<ModeloVenda> buscarVenda(String produto) {
        
        sql = "SELECT * FROM vendas WHERE medicamento like '%"+produto+"%'";
        ResultSet rs = null;
        List<ModeloVenda> vendas = new ArrayList<>();
        Statement st = null;
        
        try {
            conn = Conexao.criarConexao();
            
            st = conn.createStatement();
            
            rs = st.executeQuery(sql);
            
            //rs = stmt.executeQuery();

            while(rs.next()) {
                ModeloVenda mv = new ModeloVenda();
                
                mv.setCodigo(rs.getInt("id"));
                mv.setProduto(rs.getString("medicamento"));
                mv.setQuantidade(rs.getInt("quantidade"));
                mv.setValor(rs.getDouble("valor"));
                mv.setData(rs.getDate("data").toString());
                mv.setUsuario(rs.getString("usuario"));
                mv.setCliente(rs.getString("cliente"));
                mv.setSituacao(rs.getString("situacao"));
                
                vendas.add(mv);
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "[ERROR]: " + e);
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException err) {
                JOptionPane.showMessageDialog(null, "[ERROR]: " + err);
            }
        }
        return vendas;
    }


    // METODO PARA ALTERAR AS VENDAS
    @Override
    public void alterarVenda(ModeloVenda vn, int id) {
        
        sql = "UPDATE vendas SET medicamento=?, quantidade=?, valor=?, data=?, usuario=?, cliente=?, situacao=? WHERE id=?";
        
        try {
            conn = Conexao.criarConexao();
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, vn.getProduto());
            stmt.setInt(2, vn.getQuantidade());
            stmt.setDouble(3, vn.getValor());
            stmt.setString(4, vn.getData());
            stmt.setString(5, vn.getUsuario());
            stmt.setString(6, vn.getCliente());
            stmt.setString(7, vn.getSituacao());
            stmt.setInt(8, id);
            
            stmt.execute();
            JOptionPane.showMessageDialog(null, "Atualizacao bem Sucedida");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Atualizacao mal Sucedida \n " + e);
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, "[ERROR]: " + er);
            }
        }
    }
    
    
    
}
