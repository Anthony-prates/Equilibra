package equilibra.dao;

import equilibra.model.Carteira;
import equilibra.model.Usuario;
import equilibra.repository.CarteiraRepository;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

@Repository
public class CarteiraDAO implements CarteiraRepository {

    private static final RowMapper<Carteira> MAPEADOR = (rs, linha) -> {
        Carteira carteira = new Carteira();
        carteira.setId(rs.getInt("id"));
        carteira.setNome(rs.getString("nome"));
        Usuario usuario = new Usuario();
        usuario.setId(rs.getInt("usuario_id"));
        carteira.setUsuario(usuario);
        return carteira;
    };

    private final JdbcTemplate jdbc;

    public CarteiraDAO(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public void inserir(Carteira carteira) {
        KeyHolder chave = new GeneratedKeyHolder();
        jdbc.update(conn -> {
            PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO carteira (nome, usuario_id) VALUES (?, ?)", Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, carteira.getNome());
            stmt.setInt(2, carteira.getUsuario().getId());
            return stmt;
        }, chave);
        carteira.setId(chave.getKey().intValue());
    }

    @Override
    public List<Carteira> buscarPorUsuario(int usuarioId) {
        return jdbc.query("SELECT id, nome, usuario_id FROM carteira WHERE usuario_id = ? ORDER BY nome",
                MAPEADOR, usuarioId);
    }

    @Override
    public Carteira buscarPorId(int id) {
        List<Carteira> achadas = jdbc.query("SELECT id, nome, usuario_id FROM carteira WHERE id = ?", MAPEADOR, id);
        return achadas.isEmpty() ? null : achadas.get(0);
    }

    @Override
    public void atualizar(Carteira carteira) {
        jdbc.update("UPDATE carteira SET nome = ? WHERE id = ?", carteira.getNome(), carteira.getId());
    }

    @Override
    public void remover(int id) {
        jdbc.update("DELETE FROM carteira WHERE id = ?", id);
    }
}
