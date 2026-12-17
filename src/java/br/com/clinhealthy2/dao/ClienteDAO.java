package br.com.clinhealthy2.dao;

import br.com.clinhealthy2.model.Cliente;
import br.com.clinhealthy2.model.Modalidade;
import br.com.clinhealthy2.model.Plano;
import br.com.clinhealthy2.utils.SingleConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO implements GenericDAO {

    private Connection conexao;

    public ClienteDAO() throws Exception {
        conexao = SingleConnection.getConnection();
    }

    @Override
    public Boolean cadastrar(Object objeto) {
        Cliente oCliente = (Cliente) objeto;
        Boolean retorno = false;
        if (oCliente.getId() == 0) {
            retorno = this.inserir(oCliente);
        } else {
            retorno = this.alterar(oCliente);
        }
        return retorno;
    }

    @Override
    public Boolean inserir(Object objeto) {
        Cliente oCliente = (Cliente) objeto;
        PreparedStatement stmt = null;
        String sql = "insert into cliente (nomeCliente, dataNasc, cpf, telefone) values (?, ?, ?, ?) returning id";
        try {
            stmt = conexao.prepareStatement(sql);
            stmt.setString(1, oCliente.getNomeCliente());
            stmt.setDate(2, new java.sql.Date(oCliente.getDataNasc().getTime()));
            stmt.setString(3, oCliente.getCpf());
            stmt.setString(4, oCliente.getTelefone());
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                oCliente.setId(rs.getInt("id"));
            }
            this.gravarPlanos(oCliente);
            conexao.commit();
            return true;
        } catch (Exception ex) {
            try {
                System.out.println("Problemas ao cadastrar o Cliente! Erro: " + ex.getMessage());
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
        Cliente oCliente = (Cliente) objeto;
        PreparedStatement stmt = null;
        String sql = "update cliente set nomeCliente=?, dataNasc=?, cpf=?, telefone=? where id=?";
        try {
            stmt = conexao.prepareStatement(sql);
            stmt.setString(1, oCliente.getNomeCliente());
            stmt.setDate(2, new java.sql.Date(oCliente.getDataNasc().getTime()));
            stmt.setString(3, oCliente.getCpf());
            stmt.setString(4, oCliente.getTelefone());
            stmt.setInt(5, oCliente.getId());
            stmt.execute();
            this.gravarPlanos(oCliente);
            conexao.commit();
            return true;
        } catch (Exception ex) {
            try {
                System.out.println("Problemas ao alterar o Cliente! Erro: " + ex.getMessage());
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
        try {
            stmt = conexao.prepareStatement("delete from cliente_plano where cliente_id=?");
            stmt.setInt(1, numero);
            stmt.execute();

            stmt = conexao.prepareStatement("delete from cliente where id=?");
            stmt.setInt(1, numero);
            stmt.execute();
            conexao.commit();
            return true;
        } catch (Exception ex) {
            try {
                System.out.println("Problemas ao excluir o Cliente! Erro: " + ex.getMessage());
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
        String sql = "Select * from cliente where id=?";
        Cliente oCliente = null;

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, numero);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                oCliente = new Cliente();
                oCliente.setId(rs.getInt("id"));
                oCliente.setNomeCliente(rs.getString("nomeCliente"));
                oCliente.setDataNasc(rs.getDate("dataNasc"));
                oCliente.setCpf(rs.getString("cpf"));
                oCliente.setTelefone(rs.getString("telefone"));
                oCliente.setPlanos(this.listarPlanos(oCliente.getId()));
            }

        } catch (SQLException ex) {
            System.out.println("Erro ao carregar cliente: " + ex.getMessage());
            ex.printStackTrace();
        }

        return oCliente;
    }

    @Override
    public List<Object> listar() {
        List<Object> resultado = new ArrayList<>();
        String sql = "Select * from cliente order by nomeCliente";

        try (PreparedStatement stmt = conexao.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Cliente oCliente = new Cliente();
                oCliente.setId(rs.getInt("id"));
                oCliente.setNomeCliente(rs.getString("nomeCliente"));
                oCliente.setDataNasc(rs.getDate("dataNasc"));
                oCliente.setCpf(rs.getString("cpf"));
                oCliente.setTelefone(rs.getString("telefone"));
                oCliente.setPlanos(this.listarPlanos(oCliente.getId()));
                resultado.add(oCliente);
            }
        } catch (SQLException ex) {
            System.out.println("Erro ao listar clientes: " + ex.getMessage());
            ex.printStackTrace();
        }

        return resultado;
    }

    public List<Plano> listarPlanos(int idCliente) {
        List<Plano> resultado = new ArrayList<>();
        String sql = "select p.*, m.nomeModalidade "
                   + "from cliente_plano cp "
                   + "join plano p on cp.plano_id = p.id "
                   + "join modalidade m on p.modalidade_id = m.id "
                   + "where cp.cliente_id=? order by m.nomeModalidade";

        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, idCliente);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Modalidade oModalidade = new Modalidade();
                oModalidade.setId(rs.getInt("modalidade_id"));
                oModalidade.setNomeModalidade(rs.getString("nomeModalidade"));

                Plano oPlano = new Plano();
                oPlano.setId(rs.getInt("id"));
                oPlano.setDescricao(rs.getString("descricao"));
                oPlano.setPreco(rs.getDouble("preco"));
                oPlano.setModalidade(oModalidade);
                resultado.add(oPlano);
            }
        } catch (SQLException ex) {
            System.out.println("Erro ao listar planos do cliente: " + ex.getMessage());
            ex.printStackTrace();
        }

        return resultado;
    }

    private void gravarPlanos(Cliente oCliente) throws SQLException {
        PreparedStatement stmt = conexao.prepareStatement("delete from cliente_plano where cliente_id=?");
        stmt.setInt(1, oCliente.getId());
        stmt.execute();

        for (Plano oPlano : oCliente.getPlanos()) {
            stmt = conexao.prepareStatement("insert into cliente_plano (cliente_id, plano_id) values (?, ?)");
            stmt.setInt(1, oCliente.getId());
            stmt.setInt(2, oPlano.getId());
            stmt.execute();
        }
    }

    public boolean cpfExiste(String cpf, int id) {
        String sql = "SELECT COUNT(*) as quantidade_cpf FROM cliente WHERE cpf = ? and id <> ?";
        try (PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, cpf);
            stmt.setInt(2, id);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                if (rs.getInt("quantidade_cpf") > 0) {
                    return true;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
