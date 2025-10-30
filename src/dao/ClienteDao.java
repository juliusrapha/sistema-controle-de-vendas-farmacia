
package dao;

import conexoes.Conexao;
import interfaces.InterfaceClienteDao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import model.ModeloCliente;

/**
 *
 * @author Julius Raphael
 */
public class ClienteDao implements InterfaceClienteDao{

    private Connection conn = null;
    private PreparedStatement stmt = null;
    private String sql = "";
    
    
    // Salvando o cliente no banco de dados
    @Override
    public void salvarCliente(ModeloCliente cli) {
        
        sql = "INSERT INTO clientes (nome,numeroBI,telefone,bairro,cidade) VALUES (?,?,?,?,?)";
        
        try {
            conn = Conexao.criarConexao();
            stmt = conn.prepareStatement(sql);
            
            stmt.setString(1, cli.getNome());
            stmt.setString(2, cli.getNumeroBI());
            stmt.setInt(3, cli.getTelefone());
            stmt.setString(4, cli.getBairro());
            stmt.setString(5, cli.getCidade());
            
            stmt.execute();
            JOptionPane.showMessageDialog(null, "Cliente cadastrado com sucesso");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "[ERROR]: "+ e.getMessage() + "\n"
                    + e.getErrorCode() + "\n" + e.getCause() + "\n" + e.getLocalizedMessage());
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, "[ERROR]: "+ er.getMessage() + "\n"
                    + er.getErrorCode() + "\n" + er.getCause() + "\n" + er.getLocalizedMessage());
            }
        }
    }

    
    // Atualiza os dados do cliente
    @Override
    public void atualizarCliente(ModeloCliente c, int id) {
        
        sql = "UPDATE clientes SET nome=?, numeroBI=?, telefone=?, bairro=?, cidade=? WHERE id=?";
        
        try {
            conn = Conexao.criarConexao();
            stmt = conn.prepareStatement(sql);
            
            stmt.setString(1, c.getNome());
            stmt.setString(2, c.getNumeroBI());
            stmt.setInt(3, c.getTelefone());
            stmt.setString(4, c.getBairro());
            stmt.setString(5, c.getCidade());
            stmt.setInt(6, id);
            
            stmt.execute();
            
            JOptionPane.showMessageDialog(null, "Atualizacao bem Sucedida");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Atualizacao mal Sucedida"+ e.getMessage() + "\n"
                    + e.getErrorCode() + "\n" + e.getCause() + "\n" + e.getLocalizedMessage());
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, "[ERROR]: "+ er.getMessage() + "\n"
                    + er.getErrorCode() + "\n" + er.getCause() + "\n" + er.getLocalizedMessage());
            }
        }
    }

    
    // EXCLUIR CLIENTE
    @Override
    public void excluirCliente(int id) {
        
        sql = "DELETE FROM clientes WHERE id=?";
        
        try {
            conn = Conexao.criarConexao();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.execute();
            
            JOptionPane.showMessageDialog(null, "Cliente Excluido");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir cliente \n" + e);
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException er) {
                JOptionPane.showMessageDialog(null, "Atualizacao mal Sucedida"+ er.getMessage() + "\n"
                    + er.getErrorCode() + "\n" + er.getCause() + "\n" + er.getLocalizedMessage());
            }
        }
    }

    @Override
    public List<ModeloCliente> buscarCliente(String nome) {
        
        sql = "SELECT * FROM clientes WHERE nome like '%"+nome+"%'";
        ResultSet rs = null;
        List<ModeloCliente> clientes = new ArrayList<>();
        Statement st = null;
        
        try {
            conn = Conexao.criarConexao();
            
            st = conn.createStatement();
            
            rs = st.executeQuery(sql);
            
            while(rs.next()) {
                ModeloCliente cli = new ModeloCliente();
                
                cli.setId(rs.getInt("id"));
                cli.setNome(rs.getString("nome"));
                cli.setNumeroBI(rs.getString("numeroBI"));
                cli.setTelefone(rs.getInt("telefone"));
                cli.setBairro(rs.getString("bairro"));
                cli.setCidade(rs.getString("cidade"));
                
                clientes.add(cli);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Atualizacao mal Sucedida"+ e.getMessage() + "\n"
                    + e.getErrorCode() + "\n" + e.getCause() + "\n" + e.getLocalizedMessage());
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException err) {
                JOptionPane.showMessageDialog(null, "Atualizacao mal Sucedida"+ err.getMessage() + "\n"
                    + err.getErrorCode() + "\n" + err.getCause() + "\n" + err.getLocalizedMessage());
            }
        }
        
        return clientes;
    }
    
}
