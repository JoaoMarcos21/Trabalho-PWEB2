package br.edu.ifal.gestao.controller;

import br.edu.ifal.gestao.dao.AcaoDAO;
import br.edu.ifal.gestao.model.AcaoCorretiva;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Date;

@WebServlet("/acao")
public class AcaoController extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private AcaoDAO dao = new AcaoDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int eventoId = Integer.parseInt(request.getParameter("eventoId"));
        String tipo = request.getParameter("tipo");
        String responsavel = request.getParameter("responsavel");
        Date prazo = Date.valueOf(request.getParameter("prazo"));
        String status = request.getParameter("status");

        AcaoCorretiva acao = new AcaoCorretiva();
        acao.setEventoId(eventoId);
        acao.setTipo(tipo);
        acao.setResponsavel(responsavel);
        acao.setPrazo(prazo);
        acao.setStatus(status);

        dao.inserir(acao);

        response.sendRedirect("servico?acao=listar");
    }
}
