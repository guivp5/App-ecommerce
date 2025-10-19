
package dao;

import java.sql.*;

public class ConexaoMySQL extends ConexaoDB {
    private Connection conexao;

    @Override
    public void conectar() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            this.conexao = DriverManager.getConnection(url, usuario, senha);
            this.conectado = true;
            System.out.println("Conectado com sucesso ao MySQL!");

        } catch (Exception e) {
            this.conectado = false;
            System.out.println("Erro ao conectar ao MySQL: " + e.getMessage());
        }
    }

    @Override
    public void desconectar() {
        try {  // ✅ CORREÇÃO: removi os parênteses vazios
            if (this.conexao != null) {
                this.conexao.close();
                this.conectado = false;
                this.conexao = null;
                System.out.println("Desconectado do MySQL!");
            }
        } catch (SQLException e) {
            System.out.println("Erro ao desconectar do MySQL: " + e.getMessage());
        }
    }

    @Override
    public boolean testarConexao() {
        try {
            return this.conexao != null &&
                    !this.conexao.isClosed() &&
                    this.conexao.isValid(2);
        } catch (SQLException e) {
            return false;
        }
    }

    public Connection getConexao() {
        return this.conexao;
    }

    public ResultSet executeQuery(String sql) {
        try {
            Statement stmt = this.conexao.createStatement();
            return stmt.executeQuery(sql);
        } catch (SQLException e) {
            System.out.println("Erro ao executar query: " + e.getMessage());
            return null;
        }
    }
}
