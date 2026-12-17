package br.com.clinhealthy2.controller.plano;

import br.com.clinhealthy2.dao.PlanoDAO;
import br.com.clinhealthy2.model.Modalidade;
import br.com.clinhealthy2.model.Plano;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "PlanoCadastrar", urlPatterns = {"/PlanoCadastrar"})
public class PlanoCadastrar extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=iso-8859-1");
        try {

            int id = Integer.parseInt(request.getParameter("id"));
            String descricao = request.getParameter("descricao");
            String vezesSemana = request.getParameter("vezesSemana");
            double preco = Double.parseDouble(request.getParameter("preco").replace(",", "."));
            int idModalidade = Integer.parseInt(request.getParameter("idModalidade"));

            Modalidade oModalidade = new Modalidade();
            oModalidade.setId(idModalidade);

            Plano oPlano = new Plano();
            oPlano.setId(id);
            oPlano.setDescricao(descricao.trim());
            if (vezesSemana == null || vezesSemana.trim().isEmpty()) {
                oPlano.setVezesSemana(null);
            } else {
                oPlano.setVezesSemana(Integer.parseInt(vezesSemana));
            }
            oPlano.setPreco(preco);
            oPlano.setModalidade(oModalidade);

            PlanoDAO dao = new PlanoDAO();
            if (dao.cadastrar(oPlano)) {
                response.getWriter().write("1");
            } else {
                response.getWriter().write("0");
            }

        } catch (Exception ex) {
            System.out.println("Problemas no Servlet ao cadastrar Plano! Erro: " + ex.getMessage());
            ex.printStackTrace();
            response.getWriter().write("0");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Servlet para cadastrar/alterar plano";
    }
}
