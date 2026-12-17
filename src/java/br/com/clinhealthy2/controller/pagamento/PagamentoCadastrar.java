package br.com.clinhealthy2.controller.pagamento;

import br.com.clinhealthy2.dao.PagamentoDAO;
import br.com.clinhealthy2.dao.PlanoDAO;
import br.com.clinhealthy2.model.Cliente;
import br.com.clinhealthy2.model.Pagamento;
import br.com.clinhealthy2.model.Plano;
import java.io.IOException;
import java.util.Date;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "PagamentoCadastrar", urlPatterns = {"/PagamentoCadastrar"})
public class PagamentoCadastrar extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=iso-8859-1");
        try {

            int id = Integer.parseInt(request.getParameter("id"));
            int idCliente = Integer.parseInt(request.getParameter("idCliente"));
            int idPlano = Integer.parseInt(request.getParameter("idPlano"));
            double valor = Double.parseDouble(request.getParameter("valor").replace(",", "."));
            Date dataPagamento = java.sql.Date.valueOf(request.getParameter("dataPagamento"));
            String formaPagamento = request.getParameter("formaPagamento");

            PlanoDAO planoDAO = new PlanoDAO();
            Plano oPlano = (Plano) planoDAO.carregar(idPlano);

            if (dataPagamento.after(new Date())) {
                response.getWriter().write("3");
            } else if (valor <= 0) {
                response.getWriter().write("4");
            } else if (oPlano == null || valor < oPlano.getPreco()) {
                response.getWriter().write("5");
            } else {
                Cliente oCliente = new Cliente();
                oCliente.setId(idCliente);

                Pagamento oPagamento = new Pagamento();
                oPagamento.setId(id);
                oPagamento.setCliente(oCliente);
                oPagamento.setPlano(oPlano);
                oPagamento.setValor(valor);
                oPagamento.setDataPagamento(dataPagamento);
                oPagamento.setFormaPagamento(formaPagamento);

                PagamentoDAO dao = new PagamentoDAO();
                if (dao.cadastrar(oPagamento)) {
                    response.getWriter().write("1");
                } else {
                    response.getWriter().write("0");
                }
            }

        } catch (Exception ex) {
            System.out.println("Problemas no Servlet ao cadastrar Pagamento! Erro: " + ex.getMessage());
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
        return "Servlet para cadastrar/alterar pagamento";
    }
}
