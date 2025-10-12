package br.edu.ifal.gestao.dao;

import br.edu.ifal.gestao.model.IndicadorDisponibilidade;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class IndicadorDAO {

    public void inserir(IndicadorDisponibilidade indicador) {
        String sql = "INSERT INTO IndicadorDisponibilidade (servico_id, tipo, valor, meta, periodo_inicio, periodo_fim) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, indicador.getServicoId());
            stmt.setString(2, indicador.getTipo());
            stmt.setDouble(3, indicador.getValor());
            stmt.setDouble(4, indicador.getMeta());
            stmt.setDate(5, indicador.getPeriodoInicio());
            stmt.setDate(6, indicador.getPeriodoFim());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<IndicadorDisponibilidade> listarPorServico(int servicoId) {
        List<IndicadorDisponibilidade> lista = new ArrayList<>();
        String sql = "SELECT * FROM IndicadorDisponibilidade WHERE servico_id = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, servicoId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                IndicadorDisponibilidade i = new IndicadorDisponibilidade();
                i.setId(rs.getInt("id"));
                i.setServicoId(rs.getInt("servico_id"));
                i.setTipo(rs.getString("tipo"));
                i.setValor(rs.getDouble("valor"));
                i.setMeta(rs.getDouble("meta"));
                i.setPeriodoInicio(rs.getDate("periodo_inicio"));
                i.setPeriodoFim(rs.getDate("periodo_fim"));
                lista.add(i);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
}
