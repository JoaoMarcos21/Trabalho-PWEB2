package br.edu.ifal.gestao.controller;

import br.edu.ifal.gestao.dao.PeriodoAtividadeDAO;
import br.edu.ifal.gestao.model.PeriodoAtividade;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Timestamp;

@WebServlet("/periodo")
public class PeriodoController extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private PeriodoAtividadeDAO dao = new PeriodoAtividadeDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int servicoId = Integer.parseInt(request.getParameter("servicoId"));
        Timestamp inicio = Timestamp.valueOf(request.getParameter("inicio"));
        Timestamp fim = Timestamp.valueOf(request.getParameter("fim"));
        String tipo = request.getParameter("tipo");

        PeriodoAtividade periodo = new PeriodoAtividade();
        periodo.setServicoId(servicoId);
        periodo.setInicio(inicio);
        periodo.setFim(fim);
        periodo.setTipo(tipo);

        dao.inserir(periodo);

        response.sendRedirect("servico?acao=listar");
    }
}
