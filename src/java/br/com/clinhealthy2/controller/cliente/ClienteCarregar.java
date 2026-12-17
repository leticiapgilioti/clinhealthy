package br.com.clinhealthy2.controller.cliente;

import br.com.clinhealthy2.dao.ClienteDAO;
import br.com.clinhealthy2.dao.ModalidadeDAO;
import br.com.clinhealthy2.dao.PlanoDAO;
import br.com.clinhealthy2.model.Cliente;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ClienteCarregar", urlPatterns = {"/ClienteCarregar"})
public class ClienteCarregar extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=iso-8859-1");

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            ClienteDAO dao = new ClienteDAO();
            Cliente oCliente = (Cliente) dao.carregar(id);
            request.setAttribute("cliente", oCliente);

            ModalidadeDAO modalidadeDAO = new ModalidadeDAO();
            request.setAttribute("modalidades", modalidadeDAO.listar());

            PlanoDAO planoDAO = new PlanoDAO();
            request.setAttribute("planos", planoDAO.listar());

            request.getRequestDispatcher("/cadastros/cliente/clienteCadastrar.jsp").forward(request, response);

        } catch (Exception ex) {
            System.out.println("Problema no Servlet carregar Cliente! Erro: " + ex.getMessage());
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
        return "Servlet para carregar cliente para alteração";
    }
}
