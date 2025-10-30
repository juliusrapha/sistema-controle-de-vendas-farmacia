
package interfaces;

import java.util.List;
import model.ModeloVenda;
/**
 * @author Julius Raphael
 */
public interface InterfaceVendasDAO {
    
    public abstract void salvarVenda(ModeloVenda v);
    public abstract void excluirVenda(int id);
    public abstract List<ModeloVenda> buscarVenda(String nome);
    public abstract void alterarVenda(ModeloVenda vn, int id);
}
