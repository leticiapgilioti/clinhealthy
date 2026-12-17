package br.com.clinhealthy2.controller.cliente;

import br.com.clinhealthy2.dao.ClienteDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ClienteVerificarCpf", urlPatterns = {"/ClienteVerificarCpf"})
public class ClienteVerificarCpf extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=iso-8859-1");
        try {
            ClienteDAO clienteDAO = new ClienteDAO();
            String cpf = request.getParameter("cpf").replaceAll("\\D", "");
            int id = Integer.parseInt(request.getParameter("id"));
            if (clienteDAO.cpfExiste(cpf, id)) {
                response.getWriter().write("1");
            } else {
                response.getWriter().write("0");
            }

        } catch (Exception ex) {
            System.out.println("Problemas no Servlet ao validar cpf de cliente! Erro: " + ex.getMessage());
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
        return "Servlet para verificar cpf de cliente";
    }
}
