package br.com.clinhealthy2.controller.turma;

import br.com.clinhealthy2.dao.TurmaDAO;
import br.com.clinhealthy2.model.Modalidade;
import br.com.clinhealthy2.model.Turma;
import java.io.IOException;
import java.sql.Time;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "TurmaCadastrar", urlPatterns = {"/TurmaCadastrar"})
public class TurmaCadastrar extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=iso-8859-1");
        try {

            int id = Integer.parseInt(request.getParameter("id"));
            int diaSemana = Integer.parseInt(request.getParameter("diaSemana"));
            String horario = request.getParameter("horario");
            int idModalidade = Integer.parseInt(request.getParameter("idModalidade"));

            if (horario.length() == 5) {
                horario = horario + ":00";
            }

            Modalidade oModalidade = new Modalidade();
            oModalidade.setId(idModalidade);

            Turma oTurma = new Turma();
            oTurma.setId(id);
            oTurma.setDiaSemana(diaSemana);
            oTurma.setHorario(Time.valueOf(horario));
            oTurma.setModalidade(oModalidade);

            TurmaDAO dao = new TurmaDAO();
            if (dao.cadastrar(oTurma)) {
                response.getWriter().write("1");
            } else {
                response.getWriter().write("0");
            }

        } catch (Exception ex) {
            System.out.println("Problemas no Servlet ao cadastrar Turma! Erro: " + ex.getMessage());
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
        return "Servlet para cadastrar/alterar turma";
    }
}
