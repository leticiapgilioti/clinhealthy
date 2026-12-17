package br.com.clinhealthy2.controller.presenca;

import br.com.clinhealthy2.dao.PresencaDAO;
import br.com.clinhealthy2.model.Cliente;
import br.com.clinhealthy2.model.Presenca;
import br.com.clinhealthy2.model.Turma;
import java.io.IOException;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "PresencaCadastrar", urlPatterns = {"/PresencaCadastrar"})
public class PresencaCadastrar extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=iso-8859-1");
        try {

            int id = Integer.parseInt(request.getParameter("id"));
            int idCliente = Integer.parseInt(request.getParameter("idCliente"));
            int idTurma = Integer.parseInt(request.getParameter("idTurma"));
            Date dataPresenca = java.sql.Date.valueOf(request.getParameter("dataPresenca"));
            boolean presente = Boolean.parseBoolean(request.getParameter("presente"));

            Cliente oCliente = new Cliente();
            oCliente.setId(idCliente);

            Turma oTurma = new Turma();
            oTurma.setId(idTurma);

            Presenca oPresenca = new Presenca();
            oPresenca.setId(id);
            oPresenca.setCliente(oCliente);
            oPresenca.setTurma(oTurma);
            oPresenca.setDataPresenca(dataPresenca);
            oPresenca.setPresente(presente);

            PresencaDAO dao = new PresencaDAO();
            if (dao.cadastrar(oPresenca)) {
                response.getWriter().write("1");
            } else {
                response.getWriter().write("0");
            }

        } catch (Exception ex) {
            System.out.println("Problemas no Servlet ao cadastrar Presenca! Erro: " + ex.getMessage());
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
        return "Servlet para cadastrar/alterar presença";
    }
}
