package br.com.clinhealthy2.controller.cliente;

import br.com.clinhealthy2.dao.ClienteDAO;
import br.com.clinhealthy2.model.Cliente;
import br.com.clinhealthy2.model.Plano;
import br.com.clinhealthy2.utils.DocumentoValidador;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ClienteCadastrar", urlPatterns = {"/ClienteCadastrar"})
public class ClienteCadastrar extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=iso-8859-1");
        try {

            int id = Integer.parseInt(request.getParameter("id"));
            String nomeCliente = request.getParameter("nomeCliente");
            Date dataNasc = java.sql.Date.valueOf(request.getParameter("dataNasc"));
            String cpf = request.getParameter("cpf").replaceAll("\\D", "");
            String telefone = request.getParameter("telefone");
            String[] idsPlanos = request.getParameterValues("planos");

            List<Plano> planos = new ArrayList<>();
            if (idsPlanos != null) {
                for (String idPlano : idsPlanos) {
                    Plano oPlano = new Plano();
                    oPlano.setId(Integer.parseInt(idPlano));
                    planos.add(oPlano);
                }
            }

            ClienteDAO dao = new ClienteDAO();

            if (dataNasc.after(new Date())) {
                response.getWriter().write("3");
            } else if (!DocumentoValidador.isCPF(cpf)) {
                response.getWriter().write("4");
            } else if (dao.cpfExiste(cpf, id)) {
                response.getWriter().write("2");
            } else {
                Cliente oCliente = new Cliente();
                oCliente.setId(id);
                oCliente.setNomeCliente(nomeCliente.trim());
                oCliente.setDataNasc(dataNasc);
                oCliente.setCpf(cpf);
                oCliente.setTelefone(telefone.trim());
                oCliente.setPlanos(planos);

                if (dao.cadastrar(oCliente)) {
                    response.getWriter().write("1");
                } else {
                    response.getWriter().write("0");
                }
            }

        } catch (Exception ex) {
            System.out.println("Problemas no Servlet ao cadastrar Cliente! Erro: " + ex.getMessage());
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
        return "Servlet para cadastrar/alterar cliente";
    }
}
