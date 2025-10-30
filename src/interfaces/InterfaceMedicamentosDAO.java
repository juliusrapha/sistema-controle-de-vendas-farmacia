
package interfaces;

import java.util.List;
import model.ModeloMedicamento;

/**
 * @author Julius Raphael
 */
public interface InterfaceMedicamentosDAO {
    
    public abstract void salvarMedicamento(ModeloMedicamento med);
    public abstract void atualizarMedicamento(ModeloMedicamento med, int id);
    public abstract void excluirMedicamento(int id);
    public List<ModeloMedicamento> buscarMedicamento(String nome);
}
