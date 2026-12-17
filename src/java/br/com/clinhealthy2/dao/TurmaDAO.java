package br.com.clinhealthy2.dao;

import br.com.clinhealthy2.model.Modalidade;
import br.com.clinhealthy2.model.Turma;
import br.com.clinhealthy2.utils.SingleConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TurmaDAO implements GenericDAO {

    private Connection conexao;

    public TurmaDAO() throws Exception {
        conexao = SingleConnection.getConnection();
    }

    @Override
    public Boolean cadastrar(Object objeto) {
        Turma oTurma = (Turma) objeto;
        Boolean retorno = false;
        if (oTurma.getId() == 0) {
            retorno = this.inserir(oTurma);
        } else {
            retorno = this.alterar(oTurma);
        }
        return retorno;
    }

    @Override
    public Boolean inserir(Object objeto) {
        Turma oTurma = (Turma) objeto;
        PreparedStatement stmt = null;
        String sql = "insert into turma (diaSemana, horario, modalidade_id) values (?, ?, ?)";
        try {
            stmt = conexao.prepareStatement(sql);
            stmt.setInt(1, oTurma.getDiaSemana());
            stmt.setTime(2, oTurma.getHorario());
            stmt.setInt(3, oTurma.getModalidade().getId());
            stmt.execute();
            conexao.commit();
            return true;
        } catch (Exception ex) {
            try {
                System.out.println("Problemas ao cadastrar a Turma! Erro: " + ex.getMessage());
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
        Turma oTurma = (Turma) objeto;
        PreparedStatement stmt = null;
        String sql = "update turma set diaSemana=?, horario=?, modalidade_id=? where id=?";
        try {
            stmt = conexao.prepareStatement(sql);
            stmt.setInt(1, oTurma.getDiaSemana());
            stmt.setTime(2, oTurma.getHorario());
            stmt.setInt(3, oTurma.getModalidade().getId());
            stmt.setInt(4, oTurma.getId());
            stmt.execute();
            conexao.commit();
            return true;
        } catch (Exception ex) {
            try {
                System.out.println("Problemas ao alterar a Turma! Erro: " + ex.getMessage());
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
        String sql = "delete from turma where id=?";
        try {
            stmt = conexao.prepareStatement(sql);
            stmt.setInt(1, numero);
            stmt.execute();
            conexao.commit();
            return true;
        } catch (Exception ex) {
            try {
                System.out.println("Problemas ao excluir a Turma! Erro: " + ex.getMessage());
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
        String sql = "select t.*, m.nomeModalidade "
                   + "from turma t join modalidade m on t.modalidade_id = m.id "
                   + "where t.id=?";
        Turma oTurma = null;

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, numero);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                oTurma = this.montarTurma(rs);
            }

        } catch (SQLException ex) {
            System.out.println("Erro ao carregar turma: " + ex.getMessage());
            ex.printStackTrace();
        }

        return oTurma;
    }

    @Override
    public List<Object> listar() {
        List<Object> resultado = new ArrayList<>();
        String sql = "select t.*, m.nomeModalidade "
                   + "from turma t join modalidade m on t.modalidade_id = m.id "
                   + "order by m.nomeModalidade, t.diaSemana, t.horario";

        try (PreparedStatement stmt = conexao.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                resultado.add(this.montarTurma(rs));
            }
        } catch (SQLException ex) {
            System.out.println("Erro ao listar turmas: " + ex.getMessage());
            ex.printStackTrace();
        }

        return resultado;
    }

    private Turma montarTurma(ResultSet rs) throws SQLException {
        Modalidade oModalidade = new Modalidade();
        oModalidade.setId(rs.getInt("modalidade_id"));
        oModalidade.setNomeModalidade(rs.getString("nomeModalidade"));

        Turma oTurma = new Turma();
        oTurma.setId(rs.getInt("id"));
        oTurma.setDiaSemana(rs.getInt("diaSemana"));
        oTurma.setHorario(rs.getTime("horario"));
        oTurma.setModalidade(oModalidade);
        return oTurma;
    }
}
