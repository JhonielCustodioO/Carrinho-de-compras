package com.example.Atividade3.model.conexao;

import java.sql.Connection;

public interface ConexaoJDBC {
    Connection criarConexao();
}
