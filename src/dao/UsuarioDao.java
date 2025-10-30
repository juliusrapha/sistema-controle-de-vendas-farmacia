
package dao;

import conexoes.Conexao;
import interfaces.InterfaceUsuariosDAO;
import java.util.List;
import model.ModeloUsuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.swing.JOptionPane;
/**
 *
 * @author Julius Raphael
 */
public class UsuarioDao implements InterfaceUsuariosDAO {

    private Connection conn = null;
    private PreparedStatement stmt = null;
    String sql;
    
    
    // Salvando o usuario no banco de dados
    @Override
    public void salvarUsuario(ModeloUsuario usuario) {
        
        sql = "INSERT INTO usuarios (nome,tipo,username,senha, ativo) VALUES (?,?,?,?,?)";
        
        try {
            conn = Conexao.criarConexao();
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getTipoUsuario());
            stmt.setString(3, usuario.getUsuario());
            stmt.setString(4, usuario.getSenha());
            stmt.setInt(5, 1);
            
            stmt.execute();
            JOptionPane.showMessageDialog(null, "Usuario Cadastrado com sucesso");
        } catch (SQLException err) {
            Logger.getLogger(UsuarioDao.class.getName()).log(Level.SEVERE, null, err);
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException er) {
                Logger.getLogger(UsuarioDao.class.getName()).log(Level.SEVERE, null, er);
            }
        }
    }
    
    
    // Alterando o usuario no banco de dados
    @Override
    public void atualizarUsuario(ModeloUsuario u, int id) {
        
        sql = "UPDATE usuarios SET nome=?, username=?, tipo=?, senha=? WHERE id=?";
        
        try {
            conn = Conexao.criarConexao();
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, u.getNome());
            stmt.setString(2, u.getUsuario());
            stmt.setString(3, u.getTipoUsuario());
            stmt.setString(4, u.getSenha());
            stmt.setInt(5, u.getId());
            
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
                Logger.getLogger(UsuarioDao.class.getName()).log(Level.SEVERE, null, er);
            }
        }
        
    }
    
    
    
    // Excluindo o usuario
    @Override
    public void excluirUsuario(int id) {
        sql = "DELETE FROM usuarios WHERE id=?";
        
        try {
            conn = Conexao.criarConexao();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.execute();
            
            JOptionPane.showMessageDialog(null, "Usuario Excluido");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Usuario \n" + e);
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException er) {
                Logger.getLogger(UsuarioDao.class.getName()).log(Level.SEVERE, null, er);
            }
        }
    }
    
    
    
    // Buscando os usuarios no banco de dados
    @Override
    public List<ModeloUsuario> buscarUsuario(ModeloUsuario u) {
        
        sql = "SELECT * FROM usuarios WHERE nome like '%"+u.getNome()+"%' OR username like '%"+u.getUsuario()+"%'";
        ResultSet rs = null;
        List<ModeloUsuario> usuarios = new ArrayList<>();
        Statement st = null;
        
        try {
            conn = Conexao.criarConexao();
            
            st = conn.createStatement();
            
            rs = st.executeQuery(sql);
            
            //rs = stmt.executeQuery();

            while(rs.next()) {
                ModeloUsuario usu = new ModeloUsuario();
                
                usu.setId(rs.getInt("id"));
                usu.setNome(rs.getString("nome"));
                usu.setUsuario(rs.getString("username"));
                usu.setSenha(rs.getString("senha"));
                usu.setTipoUsuario(rs.getString("tipo"));
                usu.setAtivo(rs.getBoolean("ativo"));
                
                usuarios.add(usu);
            }
            
        } catch (SQLException e) {
            Logger.getLogger(UsuarioDao.class.getName()).log(Level.SEVERE, null, e);
        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
            } catch (SQLException err) {
                Logger.getLogger(UsuarioDao.class.getName()).log(Level.SEVERE, null, err);
            }
        }
        return usuarios;
    }
    
    
}
