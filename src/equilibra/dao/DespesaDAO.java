package equilibra.dao;

import equilibra.model.DespesaFatura;
import equilibra.repository.DespesaRepository;
import equilibra.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class DespesaDAO implements DespesaRepository {

    private static final DateTimeFormatter FORMATO_DATA_BANCO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Override
    public void inserir(int cartaoId, DespesaFatura despesa) {
        String sql = "INSERT INTO despesa_fatura "
                + "(descricao, valor, valor_parcela, parcelas, categoria, data, cartao_id) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            preencherCampos(stmt, despesa);
            stmt.setInt(7, cartaoId);
            stmt.executeUpdate();

            try (ResultSet keys = stmt.getGeneratedKeys()) {
                if (keys.next()) {
                    despesa.setId(keys.getInt(1));
                }
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao inserir despesa.", ex);
        }
    }

    @Override
    public List<DespesaFatura> buscarPorCartaoId(int cartaoId) {
        String sql = "SELECT id, descricao, valor, valor_parcela, parcelas, categoria, data "
                + "FROM despesa_fatura WHERE cartao_id = ?";
        List<DespesaFatura> despesas = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, cartaoId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    despesas.add(mapearDespesa(rs));
                }
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao buscar despesas.", ex);
        }
        return despesas;
    }

    @Override
    public void atualizar(DespesaFatura despesa) {
        String sql = "UPDATE despesa_fatura SET descricao = ?, valor = ?, valor_parcela = ?, "
                + "parcelas = ?, categoria = ?, data = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            preencherCampos(stmt, despesa);
            stmt.setInt(7, despesa.getId());
            stmt.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao atualizar despesa.", ex);
        }
    }

    @Override
    public void remover(int id) {
        String sql = "DELETE FROM despesa_fatura WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao remover despesa.", ex);
        }
    }

    @Override
    public void removerPorCartao(int cartaoId) {
        String sql = "DELETE FROM despesa_fatura WHERE cartao_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, cartaoId);
            stmt.executeUpdate();
        } catch (SQLException ex) {
            throw new RuntimeException("Erro ao remover despesas do cartão.", ex);
        }
    }

    private void preencherCampos(PreparedStatement stmt, DespesaFatura despesa) throws SQLException {
        stmt.setString(1, despesa.getDescricao());
        stmt.setBigDecimal(2, despesa.getValor());
        stmt.setBigDecimal(3, despesa.getValorParcela());
        stmt.setInt(4, despesa.getParcelas());
        stmt.setString(5, despesa.getCategoria());
        stmt.setString(6, despesa.getData().format(FORMATO_DATA_BANCO));
    }

    private DespesaFatura mapearDespesa(ResultSet rs) throws SQLException {
        DespesaFatura despesa = new DespesaFatura();
        despesa.setId(rs.getInt("id"));
        despesa.setDescricao(rs.getString("descricao"));
        despesa.setValor(rs.getBigDecimal("valor"));
        despesa.setValorParcela(rs.getBigDecimal("valor_parcela"));
        despesa.setParcelas(rs.getInt("parcelas"));
        despesa.setCategoria(rs.getString("categoria"));
        despesa.setData(LocalDate.parse(rs.getString("data"), FORMATO_DATA_BANCO));
        return despesa;
    }
}
