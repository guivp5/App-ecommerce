package dao;

import java.sql.*;

public abstract class ConexaoDB {
    //Metodos que todas as conexoes terao
    protected String url;
    protected String usuario;
    protected String senha;
    protected boolean conectado;

    //Metodos que todas as conexoes devem implementar
    public abstract void conectar();

    public abstract void desconectar();

    public abstract boolean testarConexao();

    //Metodos concretos -> comum a todos
    public boolean estaConectado() {
        return conectado;
    }

    public void configurarConexao(String url, String usuario, String senha) {
        this.url = url;
        this.usuario = usuario;
        this.senha = senha;
    }
}