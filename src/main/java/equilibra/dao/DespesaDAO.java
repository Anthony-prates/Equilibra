package equilibra.dao;

import equilibra.model.DespesaFatura;
import equilibra.repository.DespesaRepository;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

@Repository
public class DespesaDAO implements DespesaRepository {

    private static final DateTimeFormatter FORMATO_DATA_BANCO = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private static final String COLUNAS = "id, descricao, valor, valor_parcela, parcelas, categoria, data, cartao_id";

    private static final RowMapper<DespesaFatura> MAPEADOR = (rs, linha) -> {
        DespesaFatura despesa = new DespesaFatura();
        despesa.setId(rs.getInt("id"));
        despesa.setCartaoId(rs.getInt("cartao_id"));
        despesa.setDescricao(rs.getString("descricao"));
        despesa.setValor(rs.getBigDecimal("valor"));
        despesa.setValorParcela(rs.getBigDecimal("valor_parcela"));
        despesa.setParcelas(rs.getInt("parcelas"));
        despesa.setCategoria(rs.getString("categoria"));
        despesa.setData(LocalDate.parse(rs.getString("data"), FORMATO_DATA_BANCO));
        return despesa;
    };

    private final JdbcTemplate jdbc;

    public DespesaDAO(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public void inserir(int cartaoId, DespesaFatura despesa) {
        KeyHolder chave = new GeneratedKeyHolder();
        jdbc.update(conn -> {
            PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO despesa_fatura (descricao, valor, valor_parcela, parcelas, categoria, data, cartao_id) "
                            + "VALUES (?, ?, ?, ?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, despesa.getDescricao());
            stmt.setBigDecimal(2, despesa.getValor());
            stmt.setBigDecimal(3, despesa.getValorParcela());
            stmt.setInt(4, despesa.getParcelas());
            stmt.setString(5, despesa.getCategoria());
            stmt.setString(6, despesa.getData().format(FORMATO_DATA_BANCO));
            stmt.setInt(7, cartaoId);
            return stmt;
        }, chave);
        despesa.setId(chave.getKey().intValue());
    }

    @Override
    public List<DespesaFatura> buscarPorCartaoId(int cartaoId) {
        return jdbc.query("SELECT " + COLUNAS + " FROM despesa_fatura WHERE cartao_id = ?", MAPEADOR, cartaoId);
    }

    @Override
    public DespesaFatura buscarPorId(int id) {
        List<DespesaFatura> achadas = jdbc.query("SELECT " + COLUNAS + " FROM despesa_fatura WHERE id = ?", MAPEADOR, id);
        return achadas.isEmpty() ? null : achadas.get(0);
    }

    @Override
    public void atualizar(DespesaFatura despesa) {
        jdbc.update("UPDATE despesa_fatura SET descricao = ?, valor = ?, valor_parcela = ?, "
                        + "parcelas = ?, categoria = ?, data = ? WHERE id = ?",
                despesa.getDescricao(), despesa.getValor(), despesa.getValorParcela(), despesa.getParcelas(),
                despesa.getCategoria(), despesa.getData().format(FORMATO_DATA_BANCO), despesa.getId());
    }

    @Override
    public void remover(int id) {
        jdbc.update("DELETE FROM despesa_fatura WHERE id = ?", id);
    }

    @Override
    public void removerPorCartao(int cartaoId) {
        jdbc.update("DELETE FROM despesa_fatura WHERE cartao_id = ?", cartaoId);
    }
}
