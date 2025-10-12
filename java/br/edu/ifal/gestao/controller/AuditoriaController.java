package br.edu.ifal.gestao.controller;

import br.edu.ifal.gestao.dao.AuditoriaDAO;
import br.edu.ifal.gestao.model.Auditoria;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Timestamp;

@WebServlet("/auditoria")
public class AuditoriaController extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private AuditoriaDAO dao = new AuditoriaDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int servicoId = Integer.parseInt(request.getParameter("servicoId"));
        String filtro = request.getParameter("filtro");
        String resultado = request.getParameter("resultado");

        Auditoria auditoria = new Auditoria();
        auditoria.setServicoId(servicoId);
        auditoria.setDataConsulta(new Timestamp(System.currentTimeMillis()));
        auditoria.setFiltroAplicado(filtro);
        auditoria.setResultado(resultado);

        dao.registrar(auditoria);

        response.sendRedirect("servico?acao=listar");
    }
}
