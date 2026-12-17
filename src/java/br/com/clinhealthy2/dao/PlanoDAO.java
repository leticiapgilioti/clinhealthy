package br.com.clinhealthy2.dao;

import br.com.clinhealthy2.model.Modalidade;
import br.com.clinhealthy2.model.Plano;
import br.com.clinhealthy2.utils.SingleConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class PlanoDAO implements GenericDAO {

    private Connection conexao;

    public PlanoDAO() throws Exception {
        conexao = SingleConnection.getConnection();
    }

    @Override
    public Boolean cadastrar(Object objeto) {
        Plano oPlano = (Plano) objeto;
        Boolean retorno = false;
        if (oPlano.getId() == 0) {
            retorno = this.inserir(oPlano);
        } else {
            retorno = this.alterar(oPlano);
        }
        return retorno;
    }

    @Override
    public Boolean inserir(Object objeto) {
        Plano oPlano = (Plano) objeto;
        PreparedStatement stmt = null;
        String sql = "insert into plano (descricao, vezesSemana, preco, modalidade_id) values (?, ?, ?, ?)";
        try {
            stmt = conexao.prepareStatement(sql);
            stmt.setString(1, oPlano.getDescricao());
            if (oPlano.getVezesSemana() == null) {
                stmt.setNull(2, Types.INTEGER);
            } else {
                stmt.setInt(2, oPlano.getVezesSemana());
            }
            stmt.setDouble(3, oPlano.getPreco());
            stmt.setInt(4, oPlano.getModalidade().getId());
            stmt.execute();
            conexao.commit();
            return true;
        } catch (Exception ex) {
            try {
                System.out.println("Problemas ao cadastrar o Plano! Erro: " + ex.getMessage());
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
        Plano oPlano = (Plano) objeto;
        PreparedStatement stmt = null;
        String sql = "update plano set descricao=?, vezesSemana=?, preco=?, modalidade_id=? where id=?";
        try {
            stmt = conexao.prepareStatement(sql);
            stmt.setString(1, oPlano.getDescricao());
            if (oPlano.getVezesSemana() == null) {
                stmt.setNull(2, Types.INTEGER);
            } else {
                stmt.setInt(2, oPlano.getVezesSemana());
            }
            stmt.setDouble(3, oPlano.getPreco());
            stmt.setInt(4, oPlano.getModalidade().getId());
            stmt.setInt(5, oPlano.getId());
            stmt.execute();
            conexao.commit();
            return true;
        } catch (Exception ex) {
            try {
                System.out.println("Problemas ao alterar o Plano! Erro: " + ex.getMessage());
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
        String sql = "delete from plano where id=?";
        try {
            stmt = conexao.prepareStatement(sql);
            stmt.setInt(1, numero);
            stmt.execute();
            conexao.commit();
            return true;
        } catch (Exception ex) {
            try {
                System.out.println("Problemas ao excluir o Plano! Erro: " + ex.getMessage());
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
        String sql = "select p.*, m.nomeModalidade "
                   + "from plano p join modalidade m on p.modalidade_id = m.id "
                   + "where p.id=?";
        Plano oPlano = null;

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, numero);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                oPlano = this.montarPlano(rs);
            }

        } catch (SQLException ex) {
            System.out.println("Erro ao carregar plano: " + ex.getMessage());
            ex.printStackTrace();
        }

        return oPlano;
    }

    @Override
    public List<Object> listar() {
        List<Object> resultado = new ArrayList<>();
        String sql = "select p.*, m.nomeModalidade "
                   + "from plano p join modalidade m on p.modalidade_id = m.id "
                   + "order by m.nomeModalidade, p.id";

        try (PreparedStatement stmt = conexao.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                resultado.add(this.montarPlano(rs));
            }
        } catch (SQLException ex) {
            System.out.println("Erro ao listar planos: " + ex.getMessage());
            ex.printStackTrace();
        }

        return resultado;
    }

    private Plano montarPlano(ResultSet rs) throws SQLException {
        Modalidade oModalidade = new Modalidade();
        oModalidade.setId(rs.getInt("modalidade_id"));
        oModalidade.setNomeModalidade(rs.getString("nomeModalidade"));

        Plano oPlano = new Plano();
        oPlano.setId(rs.getInt("id"));
        oPlano.setDescricao(rs.getString("descricao"));
        int vezesSemana = rs.getInt("vezesSemana");
        if (rs.wasNull()) {
            oPlano.setVezesSemana(null);
        } else {
            oPlano.setVezesSemana(vezesSemana);
        }
        oPlano.setPreco(rs.getDouble("preco"));
        oPlano.setModalidade(oModalidade);
        return oPlano;
    }
}
