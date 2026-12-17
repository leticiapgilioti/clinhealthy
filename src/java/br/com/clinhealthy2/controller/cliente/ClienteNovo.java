package br.com.clinhealthy2.controller.cliente;

import br.com.clinhealthy2.dao.ModalidadeDAO;
import br.com.clinhealthy2.dao.PlanoDAO;
import br.com.clinhealthy2.model.Cliente;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ClienteNovo", urlPatterns = {"/ClienteNovo"})
public class ClienteNovo extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=iso-8859-1");
        try {
            Cliente oCliente = new Cliente();
            request.setAttribute("cliente", oCliente);

            ModalidadeDAO modalidadeDAO = new ModalidadeDAO();
            request.setAttribute("modalidades", modalidadeDAO.listar());

            PlanoDAO planoDAO = new PlanoDAO();
            request.setAttribute("planos", planoDAO.listar());

            request.getRequestDispatcher("/cadastros/cliente/clienteCadastrar.jsp").forward(request, response);
        } catch (Exception ex) {
            System.out.println("Problema no Servlet novo Cliente! Erro: " + ex.getMessage());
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
        return "Servlet para abrir o formulário de novo cliente";
    }
}
