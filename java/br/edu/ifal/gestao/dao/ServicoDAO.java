package br.edu.ifal.gestao.dao;

import br.edu.ifal.gestao.model.Servico;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServicoDAO {

    public void inserir(Servico servico) {
        String sql = "INSERT INTO Servico (nome, tipo, status, responsavel) VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, servico.getNome());
            stmt.setString(2, servico.getTipo());
            stmt.setString(3, servico.getStatus());
            stmt.setString(4, servico.getResponsavel());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Servico> listarTodos() {
        List<Servico> lista = new ArrayList<>();
        String sql = "SELECT * FROM Servico";

        try (Connection conn = Conexao.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Servico servico = new Servico();
                servico.setId(rs.getInt("id"));
                servico.setNome(rs.getString("nome"));
                servico.setTipo(rs.getString("tipo"));
                servico.setStatus(rs.getString("status"));
                servico.setResponsavel(rs.getString("responsavel"));
                lista.add(servico);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    public Servico buscarPorId(int id) {
        String sql = "SELECT * FROM Servico WHERE id = ?";
        Servico servico = null;

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                servico = new Servico();
                servico.setId(rs.getInt("id"));
                servico.setNome(rs.getString("nome"));
                servico.setTipo(rs.getString("tipo"));
                servico.setStatus(rs.getString("status"));
                servico.setResponsavel(rs.getString("responsavel"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return servico;
    }

    public void atualizar(Servico servico) {
        String sql = "UPDATE Servico SET nome = ?, tipo = ?, status = ?, responsavel = ? WHERE id = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, servico.getNome());
            stmt.setString(2, servico.getTipo());
            stmt.setString(3, servico.getStatus());
            stmt.setString(4, servico.getResponsavel());
            stmt.setInt(5, servico.getId());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void excluir(int id) {
        String sql = "DELETE FROM Servico WHERE id = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
