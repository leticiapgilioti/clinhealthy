package br.com.clinhealthy2.controller.estoque;

import br.com.clinhealthy2.dao.EstoqueDAO;
import br.com.clinhealthy2.model.Estoque;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "EstoqueCarregar", urlPatterns = {"/EstoqueCarregar"})
public class EstoqueCarregar extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=iso-8859-1");

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            EstoqueDAO dao = new EstoqueDAO();
            Estoque oEstoque = (Estoque) dao.carregar(id);
            request.setAttribute("estoque", oEstoque);
            request.getRequestDispatcher("/cadastros/estoque/estoqueCadastrar.jsp").forward(request, response);

        } catch (Exception ex) {
            System.out.println("Problema no Servlet carregar Estoque! Erro: " + ex.getMessage());
            ex.printStackTrace();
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
        return "Servlet para carregar Estoque para alteração";
    }
}