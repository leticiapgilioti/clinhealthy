package br.com.clinhealthy2.controller.pagamento;

import br.com.clinhealthy2.dao.ClienteDAO;
import br.com.clinhealthy2.model.Pagamento;
import java.io.IOException;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "PagamentoNovo", urlPatterns = {"/PagamentoNovo"})
public class PagamentoNovo extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=iso-8859-1");
        try {
            Pagamento oPagamento = new Pagamento();
            oPagamento.setDataPagamento(new Date());
            request.setAttribute("pagamento", oPagamento);

            ClienteDAO clienteDAO = new ClienteDAO();
            request.setAttribute("clientes", clienteDAO.listar());

            request.getRequestDispatcher("/cadastros/pagamento/pagamentoCadastrar.jsp").forward(request, response);
        } catch (Exception ex) {
            System.out.println("Problema no Servlet novo Pagamento! Erro: " + ex.getMessage());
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
        return "Servlet para abrir o formulário de novo pagamento";
    }
}
