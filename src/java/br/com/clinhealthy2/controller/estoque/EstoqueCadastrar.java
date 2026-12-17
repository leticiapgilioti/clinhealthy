package br.com.clinhealthy2.controller.estoque;

import br.com.clinhealthy2.dao.EstoqueDAO;
import br.com.clinhealthy2.model.Estoque;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "EstoqueCadastrar", urlPatterns = {"/EstoqueCadastrar"})
public class EstoqueCadastrar extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=iso-8859-1");
        try {

            int id = Integer.parseInt(request.getParameter("id"));
            String nomeItem = request.getParameter("nomeItem");
            String descricao = request.getParameter("descricao");
            int quantidade = Integer.parseInt(request.getParameter("quantidade"));

            if (descricao == null) {
                descricao = "";
            }

            Estoque oEstoque = new Estoque();
            oEstoque.setId(id);
            oEstoque.setNomeItem(nomeItem.trim());
            oEstoque.setDescricao(descricao.trim());
            oEstoque.setQuantidade(quantidade);

            EstoqueDAO dao = new EstoqueDAO();
            if (dao.cadastrar(oEstoque)) {
                response.getWriter().write("1");
            } else {
                response.getWriter().write("0");
            }

        } catch (Exception ex) {
            System.out.println("Problemas no Servlet ao cadastrar Estoque! Erro: " + ex.getMessage());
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
        return "Servlet para cadastrar/alterar estoque";
    }
}