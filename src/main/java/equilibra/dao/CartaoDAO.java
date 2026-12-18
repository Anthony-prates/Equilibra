package equilibra.dao;

import equilibra.model.Cartao;
import equilibra.model.Carteira;
import equilibra.model.Usuario;
import equilibra.repository.CartaoRepository;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

@Repository
public class CartaoDAO implements CartaoRepository {

    private static final String COLUNAS = "c.id, c.nome, c.tipo, c.limite, c.vencimento_fatura, "
            + "c.melhor_dia_compra, c.carteira_id, ca.usuario_id";
    private static final String ORIGEM = "FROM cartao c JOIN carteira ca ON ca.id = c.carteira_id";

    private static final RowMapper<Cartao> MAPEADOR = (rs, linha) -> {
        Cartao cartao = new Cartao();
        cartao.setId(rs.getInt("id"));
        cartao.setNome(rs.getString("nome"));
        cartao.setTipo(rs.getString("tipo"));
        cartao.setLimite(rs.getBigDecimal("limite"));
        cartao.setVencimentoFatura(rs.getInt("vencimento_fatura"));
        cartao.setMelhorDiaCompra(rs.getInt("melhor_dia_compra"));
        Carteira carteira = new Carteira();
        carteira.setId(rs.getInt("carteira_id"));
        Usuario usuario = new Usuario();
        usuario.setId(rs.getInt("usuario_id"));
        carteira.setUsuario(usuario);
        cartao.setCarteira(carteira);
        return cartao;
    };

    private final JdbcTemplate jdbc;

    public CartaoDAO(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public void inserir(Cartao cartao) {
        KeyHolder chave = new GeneratedKeyHolder();
        jdbc.update(conn -> {
            PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO cartao (nome, tipo, limite, vencimento_fatura, melhor_dia_compra, carteira_id) "
                            + "VALUES (?, ?, ?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, cartao.getNome());
            stmt.setString(2, cartao.getTipo());
            stmt.setBigDecimal(3, cartao.getLimite());
            stmt.setInt(4, cartao.getVencimentoFatura());
            stmt.setInt(5, cartao.getMelhorDiaCompra());
            stmt.setInt(6, cartao.getCarteira().getId());
            return stmt;
        }, chave);
        cartao.setId(chave.getKey().intValue());
    }

    @Override
    public List<Cartao> buscarPorCarteiraId(int carteiraId) {
        return jdbc.query("SELECT " + COLUNAS + " " + ORIGEM + " WHERE c.carteira_id = ? ORDER BY c.nome",
                MAPEADOR, carteiraId);
    }

    @Override
    public Cartao buscarPorId(int id) {
        List<Cartao> achados = jdbc.query("SELECT " + COLUNAS + " " + ORIGEM + " WHERE c.id = ?", MAPEADOR, id);
        return achados.isEmpty() ? null : achados.get(0);
    }

    @Override
    public void atualizar(Cartao cartao) {
        jdbc.update("UPDATE cartao SET nome = ?, tipo = ?, limite = ?, vencimento_fatura = ?, "
                        + "melhor_dia_compra = ? WHERE id = ?",
                cartao.getNome(), cartao.getTipo(), cartao.getLimite(),
                cartao.getVencimentoFatura(), cartao.getMelhorDiaCompra(), cartao.getId());
    }

    @Override
    public void remover(int id) {
        jdbc.update("DELETE FROM cartao WHERE id = ?", id);
    }
}
