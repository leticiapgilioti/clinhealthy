package br.com.clinhealthy2.dao;

import br.com.clinhealthy2.model.Modalidade;
import br.com.clinhealthy2.utils.SingleConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ModalidadeDAO {

    private Connection conexao;

    public ModalidadeDAO() throws Exception {
        conexao = SingleConnection.getConnection();
    }

    public List<Object> listar() {
        List<Object> resultado = new ArrayList<>();
        String sql = "Select * from modalidade order by nomeModalidade";

        try (PreparedStatement stmt = conexao.prepareStatement(sql); ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Modalidade oModalidade = new Modalidade();
                oModalidade.setId(rs.getInt("id"));
                oModalidade.setNomeModalidade(rs.getString("nomeModalidade"));
                resultado.add(oModalidade);
            }
        } catch (SQLException ex) {
            System.out.println("Erro ao listar modalidades: " + ex.getMessage());
            ex.printStackTrace();
        }

        return resultado;
    }
}
