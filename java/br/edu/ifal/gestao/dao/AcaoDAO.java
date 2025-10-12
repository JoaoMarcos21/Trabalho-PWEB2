package br.edu.ifal.gestao.dao;

import br.edu.ifal.gestao.model.AcaoCorretiva;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AcaoDAO {

    public void inserir(AcaoCorretiva acao) {
        String sql = "INSERT INTO AcaoCorretiva (evento_id, tipo, responsavel, prazo, status) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, acao.getEventoId());
            stmt.setString(2, acao.getTipo());
            stmt.setString(3, acao.getResponsavel());
            stmt.setDate(4, acao.getPrazo());
            stmt.setString(5, acao.getStatus());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<AcaoCorretiva> listarPorEvento(int eventoId) {
        List<AcaoCorretiva> lista = new ArrayList<>();
        String sql = "SELECT * FROM AcaoCorretiva WHERE evento_id = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, eventoId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                AcaoCorretiva a = new AcaoCorretiva();
                a.setId(rs.getInt("id"));
                a.setEventoId(rs.getInt("evento_id"));
                a.setTipo(rs.getString("tipo"));
                a.setResponsavel(rs.getString("responsavel"));
                a.setPrazo(rs.getDate("prazo"));
                a.setStatus(rs.getString("status"));
                lista.add(a);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
}
