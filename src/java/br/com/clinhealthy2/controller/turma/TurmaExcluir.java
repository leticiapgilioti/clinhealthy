package br.com.clinhealthy2.controller.turma;

import br.com.clinhealthy2.dao.TurmaDAO;
import br.com.clinhealthy2.dao.GenericDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "TurmaExcluir", urlPatterns = {"/TurmaExcluir"})
public class TurmaExcluir extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=iso-8859-1");
        int id = Integer.parseInt(request.getParameter("id"));

        try {
            GenericDAO dao = new TurmaDAO();
            if (dao.excluir(id)) {
                response.getWriter().write("1");
            } else {
                response.getWriter().write("0");
            }
        } catch (Exception e) {
            System.out.println("Problemas na Servlet Excluir Turma! Erro: " + e.getMessage());
            e.printStackTrace();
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
        return "Servlet para excluir turma";
    }
}