/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package interfaces;

import java.util.List;
import model.ModeloCliente;

/**
 *
 * @author Julius Raphael
 */
public interface InterfaceClienteDao {
    
    public abstract void salvarCliente(ModeloCliente u);
    public abstract void atualizarCliente(ModeloCliente u, int id);
    public abstract void excluirCliente(int id);
    public abstract List<ModeloCliente> buscarCliente(String nome);
}
