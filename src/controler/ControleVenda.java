
package controler;

import conexoes.Conexao;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
import model.ModeloVenda;
import dao.VendaDao;
import java.sql.SQLException;
import java.util.List;
/**
 * @author Julius Raphael
 */
public class ControleVenda {
    private Connection conn = null;
    private PreparedStatement stmt = null;
    private String sql;

    
    // SALVAR VENDAS
    public void salvarControle(ModeloVenda vn) {
        
        if (this.validarVenda(vn)) {
            VendaDao dao = new VendaDao();
            dao.salvarVenda(vn);
        } else {
            JOptionPane.showMessageDialog(null, "Essa venda ja foi Cadastrada");
        }
    }
    
    
    // ATUALIZAR VENDAS
    public void atualizarControle(ModeloVenda mv, int id) {
        
        VendaDao dao = new VendaDao();
        
        dao.alterarVenda(mv, id);
        
    }
    
    
    // EXCLUIR VENDAS
    public void excluirControle(int id) {
        
        VendaDao dao = new VendaDao();
        
        dao.excluirVenda(id);
        
    }
    
    
    // BUSCAR VENDAS
    public List<ModeloVenda> buscarControle(String medicamento) {
        
        VendaDao dao = new VendaDao();
        
        List<ModeloVenda> vendas = dao.buscarVenda(medicamento);
        
        return vendas;
    }
    
    
    // VALIDAR VENDA
    public boolean validarVenda(ModeloVenda vn) {
        boolean isValidado = false;
        
        sql = "SELECT * FROM vendas WHERE medicamento=? AND quantidade=? AND valor=? AND data=? AND usuario=? AND cliente=? AND situacao=?";
        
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
            
            ResultSet rs = stmt.executeQuery();
            
            isValidado = !rs.next();
            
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
        
        return isValidado;
    }
}
