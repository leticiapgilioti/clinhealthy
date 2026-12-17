package br.com.clinhealthy2.dao;

import br.com.clinhealthy2.model.Estoque;
import br.com.clinhealthy2.utils.SingleConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EstoqueDAO implements GenericDAO {

    private Connection conexao;

    public EstoqueDAO() throws Exception {
        conexao = SingleConnection.getConnection();
    }

    @Override
    public Boolean cadastrar(Object objeto) {
        Estoque oEstoque = (Estoque) objeto;
        Boolean retorno = false;
        if (oEstoque.getId() == 0) {
            retorno = this.inserir(oEstoque);
        } else {
            retorno = this.alterar(oEstoque);
        }
        return retorno;
    }

    @Override
    public Boolean inserir(Object objeto) {
        Estoque oEstoque = (Estoque) objeto;
        PreparedStatement stmt = null;
        String sql = "insert into estoque (nomeItem, descricao, quantidade) values (?, ?, ?)";
        try {
            stmt = conexao.prepareStatement(sql);
            stmt.setString(1, oEstoque.getNomeItem());
            stmt.setString(2, oEstoque.getDescricao());
            stmt.setInt(3, oEstoque.getQuantidade());
            stmt.execute();
            conexao.commit();
            return true;
        } catch (Exception ex) {
            try {
                System.out.println("Problemas ao cadastrar o Estoque! Erro: " + ex.getMessage());
                ex.printStackTrace();
                conexao.rollback();
            } catch (SQLException e) {
                System.out.println("Erro:" + e.getMessage());
                e.printStackTrace();
            }
            return false;
        }
    }

    @Override
    public Boolean alterar(Object objeto) {
        Estoque oEstoque = (Estoque) objeto;
        PreparedStatement stmt = null;
        String sql = "update estoque set nomeItem=?, descricao=?, quantidade=? where id=?";
        try {
            stmt = conexao.prepareStatement(sql);
            stmt.setString(1, oEstoque.getNomeItem());
            stmt.setString(2, oEstoque.getDescricao());
            stmt.setInt(3, oEstoque.getQuantidade());
            stmt.setInt(4, oEstoque.getId());
            stmt.execute();
            conexao.commit();
            return true;
        } catch (Exception ex) {
            try {
                System.out.println("Problemas ao alterar o Estoque! Erro: " + ex.getMessage());
                ex.printStackTrace();
                conexao.rollback();
            } catch (SQLException e) {
                System.out.println("Erro:" + e.getMessage());
                e.printStackTrace();
            }
            return false;
        }
    }

    @Override
    public Boolean excluir(int numero) {
        PreparedStatement stmt = null;
        String sql = "delete from estoque where id=?";
        try {
            stmt = conexao.prepareStatement(sql);
            stmt.setInt(1, numero);
            stmt.execute();
            conexao.commit();
            return true;
        } catch (Exception ex) {
            try {
                System.out.println("Problemas ao excluir o Estoque! Erro: " + ex.getMessage());
                ex.printStackTrace();
                conexao.rollback();
            } catch (SQLException e) {
                System.out.println("Erro:" + e.getMessage());
                e.printStackTrace();
            }
            return false;
        }
    }

    @Override
    public Object carregar(int numero) {
        String sql = "Select * from estoque where id=?";
        Estoque oEstoque = null;

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, numero);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                oEstoque = new Estoque();
                oEstoque.setId(rs.getInt("id"));
                oEstoque.setNomeItem(rs.getString("nomeItem"));
                oEstoque.setDescricao(rs.getString("descricao"));
                oEstoque.setQuantidade(rs.getInt("quantidade"));
            }

        } catch (SQLException ex) {
            System.out.println("Erro ao carregar estoque: " + ex.getMessage());
            ex.printStackTrace();
        }

        return oEstoque;
    }

    @Override
    public List<Object> listar() {
        List<Object> resultado = new ArrayList<>();
        String sql = "Select * from estoque order by id";

        try (PreparedStatement stmt = conexao.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Estoque oEstoque = new Estoque();
                oEstoque.setId(rs.getInt("id"));
                oEstoque.setNomeItem(rs.getString("nomeItem"));
                oEstoque.setDescricao(rs.getString("descricao"));
                oEstoque.setQuantidade(rs.getInt("quantidade"));
                resultado.add(oEstoque);
            }
        } catch (SQLException ex) {
            System.out.println("Erro ao listar estoque: " + ex.getMessage());
            ex.printStackTrace();
        }

        return resultado;
    }
}
