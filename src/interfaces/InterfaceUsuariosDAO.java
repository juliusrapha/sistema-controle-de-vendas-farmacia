
package interfaces;

import model.ModeloUsuario;
import java.util.List;
/**
 *
 * @author Julius Raphael
 */
public interface InterfaceUsuariosDAO {
    
    public abstract void salvarUsuario(ModeloUsuario u);
    public abstract void atualizarUsuario(ModeloUsuario u, int id);
    public abstract void excluirUsuario(int id);
    public abstract List<ModeloUsuario> buscarUsuario(ModeloUsuario u);
}
