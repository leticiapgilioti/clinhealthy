package br.com.clinhealthy2.controller.presenca;

import br.com.clinhealthy2.dao.ClienteDAO;
import br.com.clinhealthy2.dao.PresencaDAO;
import br.com.clinhealthy2.dao.TurmaDAO;
import br.com.clinhealthy2.model.Presenca;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "PresencaCarregar", urlPatterns = {"/PresencaCarregar"})
public class PresencaCarregar extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=iso-8859-1");

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            PresencaDAO dao = new PresencaDAO();
            Presenca oPresenca = (Presenca) dao.carregar(id);
            request.setAttribute("presenca", oPresenca);

            ClienteDAO clienteDAO = new ClienteDAO();
            request.setAttribute("clientes", clienteDAO.listar());

            TurmaDAO turmaDAO = new TurmaDAO();
            request.setAttribute("turmas", turmaDAO.listar());

            request.getRequestDispatcher("/cadastros/presenca/presencaCadastrar.jsp").forward(request, response);

        } catch (Exception ex) {
            System.out.println("Problema no Servlet carregar Presenca! Erro: " + ex.getMessage());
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
        return "Servlet para carregar presença para alteração";
    }
}
