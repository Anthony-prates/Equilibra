package equilibra.dao;

import equilibra.model.Cartao;
import equilibra.model.Carteira;
import equilibra.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CartaoDAO {

    public void inserir(Cartao cartao) {
        if (cartao.getCarteira() == null) {
            return;
        }

        String sql = "INSERT INTO cartao (nome, tipo, limite, vencimento_fatura, melhor_dia_compra, carteira_id) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, cartao.getNome());
            stmt.setString(2, cartao.getTipo());
            stmt.setBigDecimal(3, cartao.getLimite());
            stmt.setInt(4, cartao.getVencimentoFatura());
            stmt.setInt(5, cartao.getMelhorDiaCompra());
            stmt.setInt(6, cartao.getCarteira().getId());
            stmt.executeUpdate();

            try (ResultSet keys = stmt.getGeneratedKeys()) {
                if (keys.next()) {
                    cartao.setId(keys.getInt(1));
                }
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao inserir cartão.", ex);
        }
    }

    public List<Cartao> buscarPorCarteira(Carteira carteira) {
        if (carteira == null) {
            return new ArrayList<>();
        }
        return buscarPorCarteiraId(carteira.getId());
    }

    public List<Cartao> buscarPorCarteiraId(int carteiraId) {
        String sql = "SELECT id, nome, tipo, limite, vencimento_fatura, melhor_dia_compra, carteira_id "
                + "FROM cartao WHERE carteira_id = ? ORDER BY nome";
        List<Cartao> cartoes = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, carteiraId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    cartoes.add(mapearCartao(rs));
                }
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao buscar cartões.", ex);
        }
        return cartoes;
    }

    public Cartao buscarPorId(int id) {
        String sql = "SELECT id, nome, tipo, limite, vencimento_fatura, melhor_dia_compra, carteira_id "
                + "FROM cartao WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapearCartao(rs);
                }
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao buscar cartão.", ex);
        }
        return null;
    }

    public void atualizar(Cartao cartao) {
        String sql = "UPDATE cartao SET nome = ?, tipo = ?, limite = ?, "
                + "vencimento_fatura = ?, melhor_dia_compra = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, cartao.getNome());
            stmt.setString(2, cartao.getTipo());
            stmt.setBigDecimal(3, cartao.getLimite());
            stmt.setInt(4, cartao.getVencimentoFatura());
            stmt.setInt(5, cartao.getMelhorDiaCompra());
            stmt.setInt(6, cartao.getId());
            stmt.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao atualizar cartão.", ex);
        }
    }

    public void remover(int id) {
        String sql = "DELETE FROM cartao WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao remover cartão.", ex);
        }
    }

    private Cartao mapearCartao(ResultSet rs) throws SQLException {
        Cartao cartao = new Cartao();
        cartao.setId(rs.getInt("id"));
        cartao.setNome(rs.getString("nome"));
        cartao.setTipo(rs.getString("tipo"));
        cartao.setLimite(rs.getBigDecimal("limite"));
        cartao.setVencimentoFatura(rs.getInt("vencimento_fatura"));
        cartao.setMelhorDiaCompra(rs.getInt("melhor_dia_compra"));

        Carteira carteira = new Carteira();
        carteira.setId(rs.getInt("carteira_id"));
        cartao.setCarteira(carteira);
        return cartao;
    }
}
