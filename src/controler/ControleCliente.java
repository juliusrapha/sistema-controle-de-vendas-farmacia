
package controler;

import conexoes.Conexao;
import dao.ClienteDao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import model.ModeloCliente;

/**
 *
 * @author Julius Raphael
 */
public class ControleCliente {
    private String sql;
    private Connection connect = null;
    private PreparedStatement stmt = null;
    
    
    // SALVAMENTO DO NOVO USUARIO
    public void salvarControle(ModeloCliente u) throws SQLException {
        
        if (this.validarCliente(u)) {
            ClienteDao c = new ClienteDao();
            c.salvarCliente(u);
        } else {
            JOptionPane.showMessageDialog(null, "Ja existe um cliente com essas credencias");
        }
        
    }
    
    
    // VERIFICACAO SE HA UM USUARIO COM MESMOS DADOS
    private boolean validarCliente(ModeloCliente cliente) throws SQLException {
        boolean isValidado = false;
        sql = "SELECT * FROM clientes WHERE nome=?";
        try {
            connect = Conexao.criarConexao();
            stmt = connect.prepareStatement(sql);
            stmt.setString(1, cliente.getNome());

            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                isValidado = false;
            } else {
                isValidado = true;
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Atualizacao mal Sucedida"+ e.getMessage() + "\n"
                    + e.getErrorCode() + "\n" + e.getCause() + "\n" + e.getLocalizedMessage());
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
    public List<ModeloCliente> procurarCliente(String n) {
        
        ClienteDao clienteDao = new ClienteDao();
        List<ModeloCliente> clientes = new ArrayList<>();
        
        clientes = clienteDao.buscarCliente(n);
        
        
        return clientes;
    }
    
    
    // ATUALIZA OS DADOS DO USUARIO NO BANCO DE DADOS
    public void atualizarDados(ModeloCliente c, int i) {
        
        ClienteDao dao = new ClienteDao();
        
        dao.atualizarCliente(c, i);
        
    }
    
    
    // ELIMINA REGISTROS NO BANCO 
    public void deletarUsuario(int id) {
        
        ClienteDao dao = new ClienteDao();
        
        dao.excluirCliente(id);
    }

}
