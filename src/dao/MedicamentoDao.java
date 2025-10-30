
package dao;

import interfaces.InterfaceMedicamentosDAO;
import java.util.ArrayList;
import java.util.List;
import model.ModeloMedicamento;
import conexoes.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author Julius Raphael
 */
public class MedicamentoDao implements InterfaceMedicamentosDAO {

    private Connection conn = null;
    private PreparedStatement stmt = null;
    private String sql;
    
    @Override
    public void salvarMedicamento(ModeloMedicamento med) {
        
        sql = "INSERT INTO medicamentos (nome,descricao,quantidade,valor,usuario) VALUES (?,?,?,?,?)";
        
        try {
            conn = Conexao.criarConexao();
            stmt = conn.prepareStatement(sql);
            
            stmt.setString(1, med.getNome());
            stmt.setString(2, med.getDescricao());
            stmt.setInt(3, med.getQuantidade());
            stmt.setDouble(4, med.getValor());
            stmt.setString(5, med.getUsuario());
            
            stmt.execute();
            JOptionPane.showMessageDialog(null, "Medicamento Cadastrado com sucesso");
        } catch (SQLException err) {
            JOptionPane.showMessageDialog(null, "[ERRO] \n" + err, "ERROR", 1);
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, "[ERRO] \n" + er, "ERROR", 1);
            }
        }
    }

    @Override
    public void atualizarMedicamento(ModeloMedicamento med, int id) {
        
        sql = "UPDATE medicamentos SET nome=?, descricao=?, quantidade=?, valor=?, usuario=? WHERE id=?";
        
        try {
            conn = Conexao.criarConexao();
            stmt = conn.prepareStatement(sql);
            
            stmt.setString(1, med.getNome());
            stmt.setString(2, med.getDescricao());
            stmt.setInt(3, med.getQuantidade());
            stmt.setDouble(4, med.getValor());
            stmt.setString(5, med.getUsuario());
            stmt.setInt(6, id);
            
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
                JOptionPane.showMessageDialog(null, "[ERRO] \n" + er, "ERROR", 1);
            }
        }
    }

    @Override
    public void excluirMedicamento(int id) {
        
        sql = "DELETE FROM medicamentos WHERE id=?";
        
        try {
            conn = Conexao.criarConexao();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.execute();
            
            JOptionPane.showMessageDialog(null, "Medicamento Excluido");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Medicamento \n" + e);
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, "[ERRO] \n" + er, "ERROR", 1);
            }
        }
    }

    
    @Override
    public List<ModeloMedicamento> buscarMedicamento(String nome) {
        
        sql = "SELECT * FROM medicamentos WHERE nome like '%"+nome+"%'";
        ResultSet rs = null;
        List<ModeloMedicamento> medicamentos = new ArrayList<>();
        
        Statement st = null;
        
        try {
            conn = Conexao.criarConexao();
            
            st = conn.createStatement();
            
            rs = st.executeQuery(sql);
            
            //rs = stmt.executeQuery();

            while(rs.next()) {
                ModeloMedicamento med = new ModeloMedicamento();
                
                med.setCodigo(rs.getInt("id"));
                med.setNome(rs.getString("nome"));
                med.setDescricao(rs.getString("descricao"));
                med.setQuantidade(rs.getInt("quantidade"));
                med.setValor(rs.getDouble("valor"));
                med.setUsuario(rs.getString("usuario"));
                
                medicamentos.add(med);
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "[ERRO] \n" + e, "ERROR", 1);
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException err) {
                JOptionPane.showMessageDialog(null, "[ERRO] \n" + err, "ERROR", 1);
            }
        }
        
        return medicamentos;
    }
    
    
    
}
