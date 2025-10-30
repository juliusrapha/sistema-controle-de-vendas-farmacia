
package controler;

import conexoes.Conexao;
import model.ModeloUsuario;
import dao.UsuarioDao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
/**
 *
 * @author Julius Raphael
 */
public class ControleUsuario {
    
    private String sql;
    private Connection connect = null;
    private PreparedStatement stmt = null;
    
    
    // SALVAMENTO DO NOVO USUARIO
    public void salvarControle(ModeloUsuario u) throws SQLException {
        
        if (this.validarUsuario(u)) {
            UsuarioDao user = new UsuarioDao();
            user.salvarUsuario(u);
        } else {
            JOptionPane.showMessageDialog(null, "Ja existe um usuario com essas credencias");
        }
        
    }
    
    
    // VERIFICACAO SE HA UM USUARIO COM MESMOS DADOS
    public boolean validarUsuario(ModeloUsuario user) throws SQLException {
        boolean isValidado = false;
        sql = "SELECT * FROM usuarios WHERE nome=? AND username=?";
        try {
            connect = Conexao.criarConexao();
            stmt = connect.prepareStatement(sql);
            stmt.setString(1, user.getNome());
            stmt.setString(2, user.getUsuario());
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                isValidado = false;
            } else {
                isValidado = true;
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "ERRO: "+ e);
        } finally {
            if (connect != null) {
                connect.close();
            } 
            if (stmt != null) {
                stmt.close();
            }
        }
        
        return isValidado;
    }
    
    
    // BUSCA DOS USUARIOS NO BANCO DE DADOS
    public List<ModeloUsuario> verificarUsuario(ModeloUsuario u) {
        
        UsuarioDao userDao = new UsuarioDao();
        List<ModeloUsuario> usuarios = new ArrayList<>();
        
        usuarios = userDao.buscarUsuario(u);
        
        
        return usuarios;
    }
    
    
    // ATUALIZA OS DADOS DO USUARIO NO BANCO DE DADOS
    public void atualizarDados(ModeloUsuario user, int i) {
        
        UsuarioDao dao = new UsuarioDao();
        
        dao.atualizarUsuario(user, i);
        
    }
    
    
    // ELIMINA REGISTROS NO BANCO 
    public void deletarUsuario(int id) {
        
        UsuarioDao dao = new UsuarioDao();
        
        dao.excluirUsuario(id);
    }
    
    
}
