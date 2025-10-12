package br.edu.ifal.gestao.controller;

import br.edu.ifal.gestao.dao.ServicoDAO;
import br.edu.ifal.gestao.model.Servico;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/servico")
public class ServicoController extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private ServicoDAO servicoDAO = new ServicoDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String acao = request.getParameter("acao");

        if ("listar".equals(acao)) {
            List<Servico> servicos = servicoDAO.listarTodos();
            request.setAttribute("servicos", servicos);
            request.getRequestDispatcher("jsp/servicos.jsp").forward(request, response);
        }

        // Outras ações como editar, excluir podem ser adicionadas aqui
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nome = request.getParameter("nome");
        String tipo = request.getParameter("tipo");
        String status = request.getParameter("status");
        String responsavel = request.getParameter("responsavel");

        Servico servico = new Servico();
        servico.setNome(nome);
        servico.setTipo(tipo);
        servico.setStatus(status);
        servico.setResponsavel(responsavel);

        servicoDAO.inserir(servico);

        response.sendRedirect("servico?acao=listar");
    }
}
