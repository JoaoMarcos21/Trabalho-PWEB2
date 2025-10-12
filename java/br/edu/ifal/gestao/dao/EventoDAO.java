package br.edu.ifal.gestao.dao;

import br.edu.ifal.gestao.model.EventoIndisponibilidade;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EventoDAO {

    public void inserir(EventoIndisponibilidade evento) {
        String sql = "INSERT INTO EventoIndisponibilidade (servico_id, causa, impacto, duracao, status, data_ocorrencia) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, evento.getServicoId());
            stmt.setString(2, evento.getCausa());
            stmt.setString(3, evento.getImpacto());
            stmt.setInt(4, evento.getDuracao());
            stmt.setString(5, evento.getStatus());
            stmt.setTimestamp(6, evento.getDataOcorrencia());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<EventoIndisponibilidade> listarPorServico(int servicoId) {
        List<EventoIndisponibilidade> lista = new ArrayList<>();
        String sql = "SELECT * FROM EventoIndisponibilidade WHERE servico_id = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, servicoId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                EventoIndisponibilidade e = new EventoIndisponibilidade();
                e.setId(rs.getInt("id"));
                e.setServicoId(rs.getInt("servico_id"));
                e.setCausa(rs.getString("causa"));
                e.setImpacto(rs.getString("impacto"));
                e.setDuracao(rs.getInt("duracao"));
                e.setStatus(rs.getString("status"));
                e.setDataOcorrencia(rs.getTimestamp("data_ocorrencia"));
                lista.add(e);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
}
