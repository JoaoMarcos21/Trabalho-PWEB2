package br.edu.ifal.gestao.controller;

import br.edu.ifal.gestao.dao.IndicadorDAO;
import br.edu.ifal.gestao.model.IndicadorDisponibilidade;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Date;

@WebServlet("/indicador")
public class IndicadorController extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private IndicadorDAO dao = new IndicadorDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int servicoId = Integer.parseInt(request.getParameter("servicoId"));
        String tipo = request.getParameter("tipo");
        double valor = Double.parseDouble(request.getParameter("valor"));
        double meta = Double.parseDouble(request.getParameter("meta"));
        Date inicio = Date.valueOf(request.getParameter("periodoInicio"));
        Date fim = Date.valueOf(request.getParameter("periodoFim"));

        IndicadorDisponibilidade indicador = new IndicadorDisponibilidade();
        indicador.setServicoId(servicoId);
        indicador.setTipo(tipo);
        indicador.setValor(valor);
        indicador.setMeta(meta);
        indicador.setPeriodoInicio(inicio);
        indicador.setPeriodoFim(fim);

        dao.inserir(indicador);

        response.sendRedirect("servico?acao=listar");
    }

	public IndicadorDAO getDao() {
		return dao;
	}

	public void setDao(IndicadorDAO dao) {
		this.dao = dao;
	}
}

