package br.com.clinhealthy2.utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class SingleConnection {
   
    private static Connection conexao = null;
    private static String servidor = "jdbc:postgresql://localhost:5432/sistemaclinhealthy";
    // As credenciais vêm de variáveis de ambiente para não ficarem expostas no código.
    // Configure DB_USUARIO e DB_SENHA no seu computador (ou nas configurações do Tomcat no NetBeans).
    private static String usuario = System.getenv().getOrDefault("DB_USUARIO", "postgres");
    private static String senha = System.getenv().getOrDefault("DB_SENHA", "");
    
    static {
        try {
            conectar();
        } catch (Exception ex) {
            System.out.println("Erro ao conectar ao banco de dados");
            ex.printStackTrace();
        }
    }
    
    public SingleConnection() throws Exception{
        conectar();
    }
    
    public static void conectar() throws Exception {
        try {
            if (conexao == null){
                Class.forName("org.postgresql.Driver");
                conexao = DriverManager.getConnection(servidor, usuario, senha);        
                conexao.setAutoCommit(false);
            }
        } catch (Exception ex) {
            throw new Exception(ex.getMessage());
        }
    }
    
    public static Connection getConnection(){
        return conexao;
    }  
}

