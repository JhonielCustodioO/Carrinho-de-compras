package com.example.Atividade3.model.conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Conexaohdb implements ConexaoJDBC {

    @Override
    public Connection criarConexao() {
        try {
            Class.forName("org.h2.Driver");
            String url = "jdbc:h2:mem:bdpweb";
            String usuario = "sa";
            String senha = "";
            return DriverManager.getConnection(url, usuario, senha);
        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(Conexaohdb.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
}
