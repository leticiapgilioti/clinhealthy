package br.com.clinhealthy2.controller.plano;

import br.com.clinhealthy2.dao.ModalidadeDAO;
import br.com.clinhealthy2.dao.PlanoDAO;
import br.com.clinhealthy2.model.Plano;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "PlanoCarregar", urlPatterns = {"/PlanoCarregar"})
public class PlanoCarregar extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=iso-8859-1");

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            PlanoDAO dao = new PlanoDAO();
            Plano oPlano = (Plano) dao.carregar(id);
            request.setAttribute("plano", oPlano);

            ModalidadeDAO modalidadeDAO = new ModalidadeDAO();
            request.setAttribute("modalidades", modalidadeDAO.listar());

            request.getRequestDispatcher("/cadastros/plano/planoCadastrar.jsp").forward(request, response);

        } catch (Exception ex) {
            System.out.println("Problema no Servlet carregar Plano! Erro: " + ex.getMessage());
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
        return "Servlet para carregar plano para alteração";
    }
}
