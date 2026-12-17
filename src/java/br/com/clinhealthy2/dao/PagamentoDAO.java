package br.com.clinhealthy2.dao;

import br.com.clinhealthy2.model.Cliente;
import br.com.clinhealthy2.model.Modalidade;
import br.com.clinhealthy2.model.Pagamento;
import br.com.clinhealthy2.model.Plano;
import br.com.clinhealthy2.utils.SingleConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PagamentoDAO implements GenericDAO {

    private Connection conexao;

    public PagamentoDAO() throws Exception {
        conexao = SingleConnection.getConnection();
    }

    @Override
    public Boolean cadastrar(Object objeto) {
        Pagamento oPagamento = (Pagamento) objeto;
        Boolean retorno = false;
        if (oPagamento.getId() == 0) {
            retorno = this.inserir(oPagamento);
        } else {
            retorno = this.alterar(oPagamento);
        }
        return retorno;
    }

    @Override
    public Boolean inserir(Object objeto) {
        Pagamento oPagamento = (Pagamento) objeto;
        PreparedStatement stmt = null;
        String sql = "insert into pagamento (cliente_id, valor, dataPagamento, formaPagamento, plano_id) values (?, ?, ?, ?, ?)";
        try {
            stmt = conexao.prepareStatement(sql);
            stmt.setInt(1, oPagamento.getCliente().getId());
            stmt.setDouble(2, oPagamento.getValor());
            stmt.setDate(3, new java.sql.Date(oPagamento.getDataPagamento().getTime()));
            stmt.setString(4, oPagamento.getFormaPagamento());
            stmt.setInt(5, oPagamento.getPlano().getId());
            stmt.execute();
            conexao.commit();
            return true;
        } catch (Exception ex) {
            try {
                System.out.println("Problemas ao cadastrar o Pagamento! Erro: " + ex.getMessage());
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
        Pagamento oPagamento = (Pagamento) objeto;
        PreparedStatement stmt = null;
        String sql = "update pagamento set cliente_id=?, valor=?, dataPagamento=?, formaPagamento=?, plano_id=? where id=?";
        try {
            stmt = conexao.prepareStatement(sql);
            stmt.setInt(1, oPagamento.getCliente().getId());
            stmt.setDouble(2, oPagamento.getValor());
            stmt.setDate(3, new java.sql.Date(oPagamento.getDataPagamento().getTime()));
            stmt.setString(4, oPagamento.getFormaPagamento());
            stmt.setInt(5, oPagamento.getPlano().getId());
            stmt.setInt(6, oPagamento.getId());
            stmt.execute();
            conexao.commit();
            return true;
        } catch (Exception ex) {
            try {
                System.out.println("Problemas ao alterar o Pagamento! Erro: " + ex.getMessage());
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
        String sql = "delete from pagamento where id=?";
        try {
            stmt = conexao.prepareStatement(sql);
            stmt.setInt(1, numero);
            stmt.execute();
            conexao.commit();
            return true;
        } catch (Exception ex) {
            try {
                System.out.println("Problemas ao excluir o Pagamento! Erro: " + ex.getMessage());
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
        String sql = "select pg.*, c.nomeCliente, p.descricao, p.preco, p.modalidade_id, m.nomeModalidade "
                   + "from pagamento pg join cliente c on pg.cliente_id = c.id "
                   + "left join plano p on pg.plano_id = p.id "
                   + "left join modalidade m on p.modalidade_id = m.id "
                   + "where pg.id=?";
        Pagamento oPagamento = null;

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, numero);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                oPagamento = this.montarPagamento(rs);
            }

        } catch (SQLException ex) {
            System.out.println("Erro ao carregar pagamento: " + ex.getMessage());
            ex.printStackTrace();
        }

        return oPagamento;
    }

    @Override
    public List<Object> listar() {
        List<Object> resultado = new ArrayList<>();
        String sql = "select pg.*, c.nomeCliente, p.descricao, p.preco, p.modalidade_id, m.nomeModalidade "
                   + "from pagamento pg join cliente c on pg.cliente_id = c.id "
                   + "left join plano p on pg.plano_id = p.id "
                   + "left join modalidade m on p.modalidade_id = m.id "
                   + "order by pg.dataPagamento desc, c.nomeCliente";

        try (PreparedStatement stmt = conexao.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                resultado.add(this.montarPagamento(rs));
            }
        } catch (SQLException ex) {
            System.out.println("Erro ao listar pagamentos: " + ex.getMessage());
            ex.printStackTrace();
        }

        return resultado;
    }

    private Pagamento montarPagamento(ResultSet rs) throws SQLException {
        Cliente oCliente = new Cliente();
        oCliente.setId(rs.getInt("cliente_id"));
        oCliente.setNomeCliente(rs.getString("nomeCliente"));

        Modalidade oModalidade = new Modalidade();
        oModalidade.setId(rs.getInt("modalidade_id"));
        oModalidade.setNomeModalidade(rs.getString("nomeModalidade"));

        Plano oPlano = new Plano();
        oPlano.setId(rs.getInt("plano_id"));
        oPlano.setDescricao(rs.getString("descricao"));
        oPlano.setPreco(rs.getDouble("preco"));
        oPlano.setModalidade(oModalidade);

        Pagamento oPagamento = new Pagamento();
        oPagamento.setId(rs.getInt("id"));
        oPagamento.setCliente(oCliente);
        oPagamento.setPlano(oPlano);
        oPagamento.setValor(rs.getDouble("valor"));
        oPagamento.setDataPagamento(rs.getDate("dataPagamento"));
        oPagamento.setFormaPagamento(rs.getString("formaPagamento"));
        return oPagamento;
    }
}
