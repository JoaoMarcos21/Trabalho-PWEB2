package br.edu.ifal.gestao.dao;

import br.edu.ifal.gestao.model.Auditoria;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AuditoriaDAO {

    public void registrar(Auditoria auditoria) {
        String sql = "INSERT INTO Auditoria (servico_id, data_consulta, filtro_aplicado, resultado) VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, auditoria.getServicoId());
            stmt.setTimestamp(2, auditoria.getDataConsulta());
            stmt.setString(3, auditoria.getFiltroAplicado());
            stmt.setString(4, auditoria.getResultado());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Auditoria> listarPorServico(int servicoId) {
        List<Auditoria> lista = new ArrayList<>();
        String sql = "SELECT * FROM Auditoria WHERE servico_id = ? ORDER BY data_consulta DESC";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, servicoId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Auditoria a = new Auditoria();
                a.setId(rs.getInt("id"));
                a.setServicoId(rs.getInt("servico_id"));
                a.setDataConsulta(rs.getTimestamp("data_consulta"));
                a.setFiltroAplicado(rs.getString("filtro_aplicado"));
                a.setResultado(rs.getString("resultado"));
                lista.add(a);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
}
