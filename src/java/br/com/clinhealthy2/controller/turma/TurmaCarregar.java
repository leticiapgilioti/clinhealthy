package br.com.clinhealthy2.controller.turma;

import br.com.clinhealthy2.dao.ModalidadeDAO;
import br.com.clinhealthy2.dao.TurmaDAO;
import br.com.clinhealthy2.model.Turma;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "TurmaCarregar", urlPatterns = {"/TurmaCarregar"})
public class TurmaCarregar extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=iso-8859-1");

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            TurmaDAO dao = new TurmaDAO();
            Turma oTurma = (Turma) dao.carregar(id);
            request.setAttribute("turma", oTurma);

            ModalidadeDAO modalidadeDAO = new ModalidadeDAO();
            request.setAttribute("modalidades", modalidadeDAO.listar());

            request.getRequestDispatcher("/cadastros/turma/turmaCadastrar.jsp").forward(request, response);

        } catch (Exception ex) {
            System.out.println("Problema no Servlet carregar Turma! Erro: " + ex.getMessage());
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
        return "Servlet para carregar turma para alteração";
    }
}
