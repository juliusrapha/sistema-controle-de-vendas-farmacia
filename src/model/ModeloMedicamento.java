
package model;

/**
 *
 * @author Julius Raphael
 */
public class ModeloMedicamento {
    
    private String usuario;
    private int codigo;
    private int quantidade;
    private double valor;
    private String nome;
    private String descricao;

    
    // GETTERS & SETTERS
    public String getNome() {
        return this.nome;
    }
    
    public void setNome(String n) {
        this.nome = n;
    }
    
    public String getUsuario(){
        return this.usuario;
    }
    
    public void setUsuario(String id) {
        this.usuario = id;
    }
    
    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    
    
}
