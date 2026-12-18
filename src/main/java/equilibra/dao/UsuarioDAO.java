package equilibra.dao;

import equilibra.model.Usuario;
import equilibra.repository.UsuarioRepository;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

@Repository
public class UsuarioDAO implements UsuarioRepository {

    private static final RowMapper<Usuario> MAPEADOR = (rs, linha) -> {
        Usuario usuario = new Usuario();
        usuario.setId(rs.getInt("id"));
        usuario.setNome(rs.getString("nome"));
        usuario.setEmail(rs.getString("email"));
        usuario.setSenha(rs.getString("senha"));
        return usuario;
    };

    private final JdbcTemplate jdbc;

    public UsuarioDAO(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public void inserir(Usuario usuario) {
        KeyHolder chave = new GeneratedKeyHolder();
        jdbc.update(conn -> {
            PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO usuario (nome, email, senha) VALUES (?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());
            stmt.setString(3, usuario.getSenha());
            return stmt;
        }, chave);
        usuario.setId(chave.getKey().intValue());
    }

    @Override
    public boolean existePorEmail(String email) {
        List<Integer> achados = jdbc.queryForList(
                "SELECT 1 FROM usuario WHERE LOWER(email) = LOWER(?)", Integer.class, email);
        return !achados.isEmpty();
    }

    @Override
    public Usuario buscarPorLogin(String login) {
        List<Usuario> achados = jdbc.query(
                "SELECT id, nome, email, senha FROM usuario WHERE LOWER(nome) = LOWER(?) OR LOWER(email) = LOWER(?)",
                MAPEADOR, login, login);
        return achados.isEmpty() ? null : achados.get(0);
    }
}
