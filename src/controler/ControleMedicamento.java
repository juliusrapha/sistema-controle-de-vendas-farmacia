
package controler;

import conexoes.Conexao;
import model.ModeloMedicamento;
import dao.MedicamentoDao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;


/**
 *
 * @author Julius Raphael
 */
public class ControleMedicamento {

    Connection connect = null;
    PreparedStatement stmt = null;
    private String sql;
    
    public void salvarControle(ModeloMedicamento medica) throws SQLException {
        
        if (this.validarMedicamento(medica)) {
            MedicamentoDao dao = new MedicamentoDao();
            dao.salvarMedicamento(medica);
        } else {
            JOptionPane.showMessageDialog(null, "Impossivel cadastrar! Esse Medicamento ja existe");
        }
    }

    
    public void atualzarControle(ModeloMedicamento medica, int id) {
        MedicamentoDao dao = new MedicamentoDao();
        
        dao.atualizarMedicamento(medica, id);
    }
    
    public void deletarControle(int id) {
        MedicamentoDao dao = new MedicamentoDao();
        
        dao.excluirMedicamento(id);
        
    }
    
    
    // ENVIA A PESQUISA PARA A CLASSE MedicamentoDao
    public List<ModeloMedicamento> buscarMedicamento(String name) {
        
        MedicamentoDao dao = new MedicamentoDao();
        List<ModeloMedicamento> medicamentos = new ArrayList<>();
        
        medicamentos = dao.buscarMedicamento(name);
        
        return medicamentos;
    }
    
    
    //  V A L I D A    O    M E D I C A M E N T O
    public boolean validarMedicamento(ModeloMedicamento med) throws SQLException {
        boolean isValidado = false;
        sql = "SELECT * FROM medicamentos WHERE nome=? AND descricao=? AND quantidade=? AND valor=?";
        try {
            connect = Conexao.criarConexao();
            stmt = connect.prepareStatement(sql);
            stmt.setString(1, med.getNome());
            stmt.setString(2, med.getDescricao());
            stmt.setInt(3, med.getQuantidade());
            stmt.setDouble(4, med.getValor());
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
    
}
