package br.edu.ifal.gestao.controller;

import br.edu.ifal.gestao.dao.*;
import br.edu.ifal.gestao.model.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/dashboard")
public class DashboardController extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private ServicoDAO servicoDAO = new ServicoDAO();
    private IndicadorDAO indicadorDAO = new IndicadorDAO();
    private EventoDAO eventoDAO = new EventoDAO();
    private AcaoDAO acaoDAO = new AcaoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Servico> servicos = servicoDAO.listarTodos();
        List<IndicadorDisponibilidade> indicadores = indicadorDAO.listarPorServico(0); // ou todos
        List<EventoIndisponibilidade> eventos = eventoDAO.listarPorServico(0);
        List<AcaoCorretiva> acoes = acaoDAO.listarPorEvento(0);

        request.setAttribute("servicos", servicos);
        request.setAttribute("indicadores", indicadores);
        request.setAttribute("eventos", eventos);
        request.setAttribute("acoes", acoes);

        request.getRequestDispatcher("jsp/dashboard.jsp").forward(request, response);
    }
}
