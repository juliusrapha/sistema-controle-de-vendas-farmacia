/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package conexoes;

import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author Julius Raphael
 */
public class Conexao {
    //nome do banco de dados 
    private static final String DATABASE = "farmacia8";
    // nome do usuario
    private static final String USER = "root";
    // senha do usuario
    private static final String PASSWORD = "";
    //url do banco de dados
    private static final String DATABASE_URL = "jdbc:mysql://localhost/" + DATABASE;
    
    
    public static Connection criarConexao() {
        
        Connection conecta = null; 
        
        try {
            //criando conexao
            Class.forName("com.mysql.cj.jdbc.Driver");
            conecta = DriverManager.getConnection(DATABASE_URL, USER, PASSWORD);
        } 
        catch (ClassNotFoundException | SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return conecta;
    }
}
