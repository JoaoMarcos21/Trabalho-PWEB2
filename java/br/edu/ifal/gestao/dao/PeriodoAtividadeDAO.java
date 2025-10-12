package br.edu.ifal.gestao.dao;

import br.edu.ifal.gestao.model.PeriodoAtividade;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PeriodoAtividadeDAO {

    public void inserir(PeriodoAtividade periodo) {
        String sql = "INSERT INTO PeriodoAtividade (servico_id, inicio, fim, tipo) VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, periodo.getServicoId());
            stmt.setTimestamp(2, periodo.getInicio());
            stmt.setTimestamp(3, periodo.getFim());
            stmt.setString(4, periodo.getTipo());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<PeriodoAtividade> listarPorServico(int servicoId) {
        List<PeriodoAtividade> lista = new ArrayList<>();
        String sql = "SELECT * FROM PeriodoAtividade WHERE servico_id = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, servicoId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                PeriodoAtividade p = new PeriodoAtividade();
                p.setId(rs.getInt("id"));
                p.setServicoId(rs.getInt("servico_id"));
                p.setInicio(rs.getTimestamp("inicio"));
                p.setFim(rs.getTimestamp("fim"));
                p.setTipo(rs.getString("tipo"));
                lista.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
}
