package equilibra.dao;

import equilibra.model.Carteira;
import equilibra.model.Usuario;
import equilibra.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CarteiraDAO {

    public void inserir(Carteira carteira) {
        String sql = "INSERT INTO carteira (nome, usuario_id) VALUES (?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, carteira.getNome());
            stmt.setInt(2, carteira.getUsuario().getId());
            stmt.executeUpdate();

            try (ResultSet keys = stmt.getGeneratedKeys()) {
                if (keys.next()) {
                    carteira.setId(keys.getInt(1));
                }
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao inserir carteira.", ex);
        }
    }

    public List<Carteira> buscarPorUsuario(int usuarioId) {
        String sql = "SELECT id, nome, usuario_id FROM carteira WHERE usuario_id = ? ORDER BY nome";
        List<Carteira> carteiras = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, usuarioId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    carteiras.add(mapearCarteira(rs));
                }
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao buscar carteiras.", ex);
        }
        return carteiras;
    }

    public Carteira buscarPorId(int id) {
        String sql = "SELECT id, nome, usuario_id FROM carteira WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearCarteira(rs);
                }
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao buscar carteira.", ex);
        }
        return null;
    }

    public void atualizar(Carteira carteira) {
        String sql = "UPDATE carteira SET nome = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, carteira.getNome());
            stmt.setInt(2, carteira.getId());
            stmt.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao atualizar carteira.", ex);
        }
    }

    public void remover(int id) {
        String sql = "DELETE FROM carteira WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao remover carteira.", ex);
        }
    }

    private Carteira mapearCarteira(ResultSet rs) throws SQLException {
        Carteira carteira = new Carteira();
        carteira.setId(rs.getInt("id"));
        carteira.setNome(rs.getString("nome"));

        Usuario usuario = new Usuario();
        usuario.setId(rs.getInt("usuario_id"));
        carteira.setUsuario(usuario);
        return carteira;
    }
}
