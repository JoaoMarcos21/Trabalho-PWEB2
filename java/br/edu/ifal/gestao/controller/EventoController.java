package br.edu.ifal.gestao.controller;

import br.edu.ifal.gestao.dao.EventoDAO;
import br.edu.ifal.gestao.model.EventoIndisponibilidade;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Timestamp;

@WebServlet("/evento")
public class EventoController extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private EventoDAO dao = new EventoDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int servicoId = Integer.parseInt(request.getParameter("servicoId"));
        String causa = request.getParameter("causa");
        String impacto = request.getParameter("impacto");
        int duracao = Integer.parseInt(request.getParameter("duracao"));
        String status = request.getParameter("status");
        Timestamp dataOcorrencia = Timestamp.valueOf(request.getParameter("dataOcorrencia"));

        EventoIndisponibilidade evento = new EventoIndisponibilidade();
        evento.setServicoId(servicoId);
        evento.setCausa(causa);
        evento.setImpacto(impacto);
        evento.setDuracao(duracao);
        evento.setStatus(status);
        evento.setDataOcorrencia(dataOcorrencia);

        dao.inserir(evento);

        response.sendRedirect("servico?acao=listar");
    }
}
