package dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConexaoDeProdutos {
    private ConexaoDB conexao;


    public ConexaoDeProdutos(String banco, String usuario, String senha) {
        this.conexao = new ConexaoMySQL();
        this.conexao.configurarConexao("jdbc:mysql://localhost:3306/" + banco, usuario, senha);
        this.conexao.conectar();
    }

    public List<String> listarTabelas() {
        List<String> tabelas = new ArrayList<>();

        if (conexao.estaConectado()) {
            try {
                ConexaoMySQL mysql = (ConexaoMySQL) conexao;
                ResultSet resultSet = mysql.executeQuery("SHOW TABLES");

                while (resultSet != null && resultSet.next()) {
                    tabelas.add(resultSet.getString(1));
                }
            } catch (SQLException e) {
                System.out.println("Erro ao listar tabelas: " + e.getMessage());
            }
        }
        return tabelas;
    }

    public List<String> visualizarTabela(String nomeTabela) {
        List<String> linhas = new ArrayList<>();

        if (conexao.estaConectado()) {
            try {
                ConexaoMySQL mysql = (ConexaoMySQL) conexao;
                ResultSet resultSet = mysql.executeQuery("SELECT * FROM " + nomeTabela + " LIMIT 10");

                if (resultSet != null) {
                    // Adicionar cabeçalho
                    StringBuilder cabecalho = new StringBuilder();
                    for (int i = 1; i <= resultSet.getMetaData().getColumnCount(); i++) {
                        cabecalho.append(resultSet.getMetaData().getColumnName(i)).append("\t");
                    }
                    linhas.add(cabecalho.toString());

                    // Adicionar dados
                    while (resultSet.next()) {
                        StringBuilder linha = new StringBuilder();
                        for (int i = 1; i <= resultSet.getMetaData().getColumnCount(); i++) {
                            linha.append(resultSet.getString(i)).append("\t");
                        }
                        linhas.add(linha.toString());
                    }
                }
            } catch (SQLException e) {
                linhas.add("Erro ao acessar tabela: " + e.getMessage());
            }
        }
        return linhas;
    }

    public List<String> buscarProdutos() {
        List<String> produtos = new ArrayList<>();
        // Sua implementação existente aqui...
        return produtos;
    }
}