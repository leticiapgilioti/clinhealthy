package br.com.clinhealthy2.dao;

import br.com.clinhealthy2.model.Cliente;
import br.com.clinhealthy2.model.Modalidade;
import br.com.clinhealthy2.model.Presenca;
import br.com.clinhealthy2.model.Turma;
import br.com.clinhealthy2.utils.SingleConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PresencaDAO implements GenericDAO {

    private Connection conexao;

    public PresencaDAO() throws Exception {
        conexao = SingleConnection.getConnection();
    }

    @Override
    public Boolean cadastrar(Object objeto) {
        Presenca oPresenca = (Presenca) objeto;
        Boolean retorno = false;
        if (oPresenca.getId() == 0) {
            retorno = this.inserir(oPresenca);
        } else {
            retorno = this.alterar(oPresenca);
        }
        return retorno;
    }

    @Override
    public Boolean inserir(Object objeto) {
        Presenca oPresenca = (Presenca) objeto;
        PreparedStatement stmt = null;
        String sql = "insert into presenca (cliente_id, turma_id, dataPresenca, presente) values (?, ?, ?, ?)";
        try {
            stmt = conexao.prepareStatement(sql);
            stmt.setInt(1, oPresenca.getCliente().getId());
            stmt.setInt(2, oPresenca.getTurma().getId());
            stmt.setDate(3, new java.sql.Date(oPresenca.getDataPresenca().getTime()));
            stmt.setBoolean(4, oPresenca.isPresente());
            stmt.execute();
            conexao.commit();
            return true;
        } catch (Exception ex) {
            try {
                System.out.println("Problemas ao cadastrar a Presenca! Erro: " + ex.getMessage());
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
        Presenca oPresenca = (Presenca) objeto;
        PreparedStatement stmt = null;
        String sql = "update presenca set cliente_id=?, turma_id=?, dataPresenca=?, presente=? where id=?";
        try {
            stmt = conexao.prepareStatement(sql);
            stmt.setInt(1, oPresenca.getCliente().getId());
            stmt.setInt(2, oPresenca.getTurma().getId());
            stmt.setDate(3, new java.sql.Date(oPresenca.getDataPresenca().getTime()));
            stmt.setBoolean(4, oPresenca.isPresente());
            stmt.setInt(5, oPresenca.getId());
            stmt.execute();
            conexao.commit();
            return true;
        } catch (Exception ex) {
            try {
                System.out.println("Problemas ao alterar a Presenca! Erro: " + ex.getMessage());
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
        String sql = "delete from presenca where id=?";
        try {
            stmt = conexao.prepareStatement(sql);
            stmt.setInt(1, numero);
            stmt.execute();
            conexao.commit();
            return true;
        } catch (Exception ex) {
            try {
                System.out.println("Problemas ao excluir a Presenca! Erro: " + ex.getMessage());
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
        String sql = "select pr.*, c.nomeCliente, t.diaSemana, t.horario, t.modalidade_id, m.nomeModalidade "
                   + "from presenca pr "
                   + "join cliente c on pr.cliente_id = c.id "
                   + "join turma t on pr.turma_id = t.id "
                   + "join modalidade m on t.modalidade_id = m.id "
                   + "where pr.id=?";
        Presenca oPresenca = null;

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, numero);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                oPresenca = this.montarPresenca(rs);
            }

        } catch (SQLException ex) {
            System.out.println("Erro ao carregar presenca: " + ex.getMessage());
            ex.printStackTrace();
        }

        return oPresenca;
    }

    @Override
    public List<Object> listar() {
        List<Object> resultado = new ArrayList<>();
        String sql = "select pr.*, c.nomeCliente, t.diaSemana, t.horario, t.modalidade_id, m.nomeModalidade "
                   + "from presenca pr "
                   + "join cliente c on pr.cliente_id = c.id "
                   + "join turma t on pr.turma_id = t.id "
                   + "join modalidade m on t.modalidade_id = m.id "
                   + "order by pr.dataPresenca desc, c.nomeCliente";

        try (PreparedStatement stmt = conexao.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                resultado.add(this.montarPresenca(rs));
            }
        } catch (SQLException ex) {
            System.out.println("Erro ao listar presencas: " + ex.getMessage());
            ex.printStackTrace();
        }

        return resultado;
    }

    private Presenca montarPresenca(ResultSet rs) throws SQLException {
        Cliente oCliente = new Cliente();
        oCliente.setId(rs.getInt("cliente_id"));
        oCliente.setNomeCliente(rs.getString("nomeCliente"));

        Modalidade oModalidade = new Modalidade();
        oModalidade.setId(rs.getInt("modalidade_id"));
        oModalidade.setNomeModalidade(rs.getString("nomeModalidade"));

        Turma oTurma = new Turma();
        oTurma.setId(rs.getInt("turma_id"));
        oTurma.setDiaSemana(rs.getInt("diaSemana"));
        oTurma.setHorario(rs.getTime("horario"));
        oTurma.setModalidade(oModalidade);

        Presenca oPresenca = new Presenca();
        oPresenca.setId(rs.getInt("id"));
        oPresenca.setCliente(oCliente);
        oPresenca.setTurma(oTurma);
        oPresenca.setDataPresenca(rs.getDate("dataPresenca"));
        oPresenca.setPresente(rs.getBoolean("presente"));
        return oPresenca;
    }
}
